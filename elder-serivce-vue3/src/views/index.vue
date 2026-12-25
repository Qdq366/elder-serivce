<template>
  <div class="dashboard-container" v-loading="loading" element-loading-text="正在加载大屏数据...">
    <!-- 折线图容器 -->
    <div class="chart-card">
      <h3>培训完成率与服务好评率趋势</h3>
      <div id="lineChart" class="chart-container"></div>
    </div>

    <!-- 柱状图容器 -->
    <div class="chart-card">
      <h3>招聘进度与资源使用情况对比</h3>
      <div id="barChart" class="chart-container"></div>
    </div>

    <!-- 饼图容器 -->
    <div class="chart-card">
      <h3>资源使用情况分布</h3>
      <div id="pieChart" class="chart-container"></div>
    </div>

    <!-- 新增雷达图容器 -->
    <div class="chart-card">
      <h3>各服务项目综合能力评估</h3>
      <div id="radarChart" class="chart-container"></div>
    </div>
  </div>
</template>


<script setup>
import { onMounted, onBeforeUnmount, ref } from 'vue'
import * as echarts from 'echarts'
import { listTrainings } from '@/api/manage/trainings'
import { listRecruitments } from '@/api/manage/recruitments'
import { listApplications } from '@/api/manage/applications'
import { listBorrow } from '@/api/manage/borrow'
import { listServiceitem } from '@/api/manage/serviceitem'
import { listReservation } from '@/api/manage/reservation'
import { listDispatch } from '@/api/manage/dispatch'

// 一次性拉取较大数据量，避免分页影响统计（后端不支持新增接口，故使用大 pageSize）
const BIG_PAGE_SIZE = 1000

// ECharts实例
let lineChart
let barChart
let pieChart
let radarChart

// 统一样式色
const THEME_COLOR = '#D4B66A'

// ===================== 工具函数 =====================

/**
 * 获取最近6个月的标签（YYYY-MM 格式，含中文显示）
 * 返回 [{ key: '2026-09', label: '9月' }, ...] 从最早到最近
 */
function getRecent6Months() {
  const arr = []
  const now = new Date()
  for (let i = 5; i >= 0; i--) {
    const d = new Date(now.getFullYear(), now.getMonth() - i, 1)
    const y = d.getFullYear()
    const m = d.getMonth() + 1
    arr.push({
      key: `${y}-${String(m).padStart(2, '0')}`,
      label: `${m}月`
    })
  }
  return arr
}

/**
 * 把任意时间字段解析为 YYYY-MM 字符串
 */
function parseYearMonth(time) {
  if (!time) return ''
  // 兼容数字时间戳与字符串
  const d = new Date(time)
  if (isNaN(d.getTime())) return ''
  const y = d.getFullYear()
  const m = d.getMonth() + 1
  return `${y}-${String(m).padStart(2, '0')}`
}

/**
 * 安全取嵌套属性
 */
function safeGet(obj, path) {
  if (!obj) return undefined
  const keys = path.split('.')
  let cur = obj
  for (const k of keys) {
    if (cur == null) return undefined
    cur = cur[k]
  }
  return cur
}

/**
 * 数组求和
 */
function sum(arr) {
  return arr.reduce((acc, v) => acc + (Number(v) || 0), 0)
}

/**
 * 保留指定小数位
 */
function round(v, digits = 2) {
  if (v == null || isNaN(v)) return 0
  const f = Math.pow(10, digits)
  return Math.round(v * f) / f
}

// ===================== 数据加载 =====================

async function fetchAll() {
  const empty = { rows: [], total: 0 }
  const req = (fn) => fn({ pageNum: 1, pageSize: BIG_PAGE_SIZE })
    .then(r => r || empty)
    .catch(e => {
      console.error('[大屏数据加载失败]', e)
      return empty
    })
  const [
    trainingsRes,
    recruitmentsRes,
    applicationsRes,
    borrowRes,
    serviceitemRes,
    reservationRes,
    dispatchRes
  ] = await Promise.all([
    req(listTrainings),
    req(listRecruitments),
    req(listApplications),
    req(listBorrow),
    req(listServiceitem),
    req(listReservation),
    req(listDispatch)
  ])
  return {
    trainings: trainingsRes.rows || [],
    recruitments: recruitmentsRes.rows || [],
    applications: applicationsRes.rows || [],
    borrow: borrowRes.rows || [],
    serviceitem: serviceitemRes.rows || [],
    reservation: reservationRes.rows || [],
    dispatch: dispatchRes.rows || []
  }
}

// ===================== 各图表数据计算 =====================

/**
 * 折线图：培训完成率与服务好评率趋势（近6个月）
 *  - 培训完成率：trainings 中按 trainingDate 月份分桶，isTrained='已培训' 占比
 *  - 服务好评率：dispatch 中 serviceEvaluation.score 不为空，按月平均 score / 5 * 100
 */
function buildLineOption(data) {
  const months = getRecent6Months()
  const monthMap = new Map(months.map(m => [m.key, { trained: 0, total: 0, scoreSum: 0, scoreCnt: 0 }]))

  // 培训数据按月统计
  for (const row of data.trainings) {
    const ym = parseYearMonth(row.trainingDate || row.createdAt)
    if (!ym || !monthMap.has(ym)) continue
    const bucket = monthMap.get(ym)
    bucket.total += 1
    if (row.isTrained === '已培训' || row.isTrained === 1 || row.isTrained === '1' || row.isTrained === true) {
      bucket.trained += 1
    }
  }

  // 评价数据按月统计（dispatch.serviceEvaluation.score）
  for (const row of data.dispatch) {
    const score = safeGet(row, 'serviceEvaluation.score')
    if (score == null || score === '') continue
    // 评价时间优先用 serviceEvaluation 的更新时间，回退到 serviceExecution 时间
    const t = safeGet(row, 'serviceEvaluation.updateTime')
      || safeGet(row, 'serviceEvaluation.createTime')
      || safeGet(row, 'serviceExecution.updateTime')
      || safeGet(row, 'serviceExecution.createTime')
      || safeGet(row, 'createTime')
    const ym = parseYearMonth(t)
    if (!ym || !monthMap.has(ym)) continue
    const bucket = monthMap.get(ym)
    bucket.scoreSum += Number(score) || 0
    bucket.scoreCnt += 1
  }

  const labels = months.map(m => m.label)
  const trainingRates = months.map(m => {
    const b = monthMap.get(m.key)
    if (!b.total) return 0
    return round((b.trained / b.total) * 100)
  })
  const satisfactionRates = months.map(m => {
    const b = monthMap.get(m.key)
    if (!b.scoreCnt) return 0
    return round((b.scoreSum / b.scoreCnt) / 5 * 100)
  })

  return {
    title: {
      text: '培训完成率与服务好评率趋势',
      left: 'center',
      textStyle: { color: THEME_COLOR }
    },
    tooltip: {
      trigger: 'axis',
      formatter: params => {
        let s = params[0].axisValue + '<br/>'
        params.forEach(p => {
          s += `${p.marker}${p.seriesName}: ${p.value}%<br/>`
        })
        // 附加真实样本量，便于核对
        const idx = params[0].dataIndex
        const b = monthMap.get(months[idx].key)
        s += `<span style="color:#999;font-size:12px;">(培训样本 ${b.total} 条 / 评价样本 ${b.scoreCnt} 条)</span>`
        return s
      }
    },
    legend: {
      data: ['培训完成率', '服务好评率'],
      top: 'bottom',
      itemStyle: { color: THEME_COLOR }
    },
    xAxis: {
      type: 'category',
      data: labels,
      axisLabel: { color: '#666' },
      axisLine: { lineStyle: { color: THEME_COLOR } }
    },
    yAxis: {
      type: 'value',
      min: 0,
      max: 100,
      axisLabel: { formatter: '{value}%', color: '#666' },
      axisLine: { lineStyle: { color: THEME_COLOR } }
    },
    series: [
      {
        name: '培训完成率',
        type: 'line',
        data: trainingRates,
        itemStyle: { color: '#5470C6' },
        lineStyle: { color: '#5470C6' },
        smooth: true
      },
      {
        name: '服务好评率',
        type: 'line',
        data: satisfactionRates,
        itemStyle: { color: '#91CC75' },
        lineStyle: { color: '#91CC75' },
        smooth: true
      }
    ]
  }
}

/**
 * 柱状图：招聘进度与资源使用情况对比
 *  - 取前5条招聘信息（recruitments.title）作为 X 轴
 *  - 系列1 招聘进度：该招聘的投递量 applicationsCount（若为空则用 applications 表中该 recruitmentId 的总数）
 *  - 系列2 资源使用情况：该招聘对应 applications 中 auditStatus='通过' 的数量
 */
function buildBarOption(data) {
  const top = (data.recruitments || []).slice(0, 5)
  const labels = top.map(r => r.title || `招聘#${r.id}`)

  // 应聘按 recruitmentId 聚合
  const applyMap = new Map() // recruitmentId -> { total, passed }
  for (const a of data.applications || []) {
    const rid = a.recruitmentId
    if (rid == null) continue
    if (!applyMap.has(rid)) applyMap.set(rid, { total: 0, passed: 0 })
    const b = applyMap.get(rid)
    b.total += 1
    if (a.auditStatus === '通过') b.passed += 1
  }

  const progressData = top.map(r => {
    const v = Number(r.applicationsCount)
    if (!isNaN(v) && v > 0) return v
    // 回退：用 applications 表统计
    const b = applyMap.get(r.id)
    return b ? b.total : 0
  })
  const passedData = top.map(r => {
    const b = applyMap.get(r.id)
    return b ? b.passed : 0
  })

  return {
    title: {
      text: '招聘进度与资源使用情况对比',
      left: 'center',
      textStyle: { color: THEME_COLOR }
    },
    tooltip: {
      trigger: 'axis',
      axisPointer: { type: 'shadow' },
      formatter: params => {
        let s = params[0].axisValue + '<br/>'
        params.forEach(p => {
          s += `${p.marker}${p.seriesName}: ${p.value}<br/>`
        })
        const idx = params[0].dataIndex
        const r = top[idx]
        const b = applyMap.get(r && r.id)
        s += `<span style="color:#999;font-size:12px;">(应聘记录 ${b ? b.total : 0} 条)</span>`
        return s
      }
    },
    legend: {
      data: ['投递量', '审核通过数'],
      itemStyle: { color: THEME_COLOR },
      top: '40px'
    },
    grid: { left: '3%', right: '4%', bottom: '3%', containLabel: true },
    xAxis: {
      type: 'category',
      data: labels,
      axisLabel: { rotate: 20, color: '#666' },
      axisLine: { lineStyle: { color: THEME_COLOR } }
    },
    yAxis: {
      type: 'value',
      min: 0,
      axisLabel: { color: '#666' },
      axisLine: { lineStyle: { color: THEME_COLOR } }
    },
    series: [
      {
        name: '投递量',
        type: 'bar',
        data: progressData,
        itemStyle: { color: '#FAC858' }
      },
      {
        name: '审核通过数',
        type: 'bar',
        data: passedData,
        itemStyle: { color: '#EE6666' }
      }
    ]
  }
}

/**
 * 饼图：资源使用情况分布
 *  - 按 borrow.resourceName 分组，求 quantity 之和
 *  - 取 Top 5，其余合并为"其他"
 */
function buildPieOption(data) {
  const map = new Map()
  for (const row of data.borrow || []) {
    const name = row.resourceName || '未命名物资'
    const qty = Number(row.quantity) || 0
    map.set(name, (map.get(name) || 0) + qty)
  }
  let arr = Array.from(map.entries())
    .map(([name, value]) => ({ name, value }))
    .filter(item => item.value > 0)
    .sort((a, b) => b.value - a.value)

  const top = arr.slice(0, 5)
  if (arr.length > 5) {
    const otherSum = sum(arr.slice(5).map(i => i.value))
    if (otherSum > 0) top.push({ name: '其他', value: otherSum })
  }
  // 没数据时给个占位，避免饼图空白
  if (!top.length) top.push({ name: '暂无数据', value: 1 })

  return {
    title: {
      text: '资源使用情况分布',
      left: 'center',
      textStyle: { color: THEME_COLOR }
    },
    tooltip: {
      trigger: 'item',
      formatter: '{b}: {c} ({d}%)'
    },
    series: [
      {
        name: '资源使用',
        type: 'pie',
        radius: '55%',
        data: top,
        emphasis: {
          itemStyle: {
            shadowBlur: 10,
            shadowOffsetX: 0,
            shadowColor: 'rgba(0, 0, 0, 0.5)'
          }
        },
        label: {
          formatter: '{b}: {c} ({d}%)',
          color: '#666'
        }
      }
    ]
  }
}

/**
 * 雷达图：各服务项目综合能力评估
 *  - 取前5个 serviceitem.itemName 作为对比对象
 *  - 5个维度（归一化到0-100）：
 *    1. 预约数：reservation 关联到 serviceItem[0].id 的数量
 *    2. 派发数：dispatch.serviceReserveVo.serviceItem[0].id 关联的数量
 *    3. 执行数：dispatch.serviceExecution 非空的数量
 *    4. 评价数：dispatch.serviceEvaluation 非空的数量
 *    5. 平均评分：dispatch.serviceEvaluation.score 平均 / 5 * 100
 */
function buildRadarOption(data) {
  const items = (data.serviceitem || []).slice(0, 5)

  // 按 serviceItemId 聚合 reservation
  const reserveMap = new Map() // itemId -> count
  for (const r of data.reservation || []) {
    const id = safeGet(r, 'serviceItem.0.id') || safeGet(r, 'itemId')
    if (id == null) continue
    reserveMap.set(id, (reserveMap.get(id) || 0) + 1)
  }

  // 按 serviceItemId 聚合 dispatch（派发/执行/评价）
  const dispatchMap = new Map() // itemId -> { dispatchCnt, execCnt, evalCnt, scoreSum }
  for (const d of data.dispatch || []) {
    const id = safeGet(d, 'serviceReserveVo.serviceItem.0.id')
      || safeGet(d, 'serviceItem.0.id')
      || safeGet(d, 'itemId')
    if (id == null) continue
    if (!dispatchMap.has(id)) dispatchMap.set(id, { dispatchCnt: 0, execCnt: 0, evalCnt: 0, scoreSum: 0 })
    const b = dispatchMap.get(id)
    b.dispatchCnt += 1
    if (safeGet(d, 'serviceExecution')) b.execCnt += 1
    const ev = safeGet(d, 'serviceEvaluation')
    if (ev) {
      b.evalCnt += 1
      b.scoreSum += Number(ev.score) || 0
    }
  }

  // 计算各维度最大值用于归一化
  const dims = items.map(it => {
    const id = it.id
    const rsv = reserveMap.get(id) || 0
    const d = dispatchMap.get(id) || { dispatchCnt: 0, execCnt: 0, evalCnt: 0, scoreSum: 0 }
    const avgScore = d.evalCnt ? d.scoreSum / d.evalCnt : 0
    return {
      name: it.itemName || `项目#${id}`,
      reserve: rsv,
      dispatch: d.dispatchCnt,
      exec: d.execCnt,
      eval: d.evalCnt,
      avgScore
    }
  })

  const maxReserve = Math.max(1, ...dims.map(d => d.reserve))
  const maxDispatch = Math.max(1, ...dims.map(d => d.dispatch))
  const maxExec = Math.max(1, ...dims.map(d => d.exec))
  const maxEval = Math.max(1, ...dims.map(d => d.eval))

  const series = dims.map(d => ({
    name: d.name,
    value: [
      round(d.reserve / maxReserve * 100),
      round(d.dispatch / maxDispatch * 100),
      round(d.exec / maxExec * 100),
      round(d.eval / maxEval * 100),
      round(d.avgScore / 5 * 100)
    ]
  }))

  return {
    title: {
      text: '各服务项目综合能力评估',
      left: 'center',
      textStyle: { color: THEME_COLOR }
    },
    tooltip: {
      trigger: 'item',
      formatter: params => {
        const labels = ['预约数', '派发数', '执行数', '评价数', '平均评分']
        let s = `${params.name}<br/>`
        params.value.forEach((v, i) => {
          s += `${labels[i]}: ${v}<br/>`
        })
        return s
      }
    },
    legend: {
      data: dims.map(d => d.name),
      top: 'bottom',
      itemStyle: { color: THEME_COLOR }
    },
    radar: {
      indicator: [
        { name: '预约数', max: 100 },
        { name: '派发数', max: 100 },
        { name: '执行数', max: 100 },
        { name: '评价数', max: 100 },
        { name: '平均评分', max: 100 }
      ],
      splitArea: { areaStyle: { color: ['rgba(255,255,255,0.2)'] } },
      axisLine: { lineStyle: { color: THEME_COLOR } },
      splitLine: { lineStyle: { color: THEME_COLOR + '80' } }
    },
    series: [
      {
        name: '服务项目评估',
        type: 'radar',
        symbolSize: 6,
        lineStyle: { width: 2 },
        areaStyle: { opacity: 0.2 },
        data: series,
        itemStyle: {
          color: function (params) {
            const colors = ['#5470C6', '#91CC75', '#FAC858', '#EE6666', '#73C0DE']
            return colors[params.dataIndex % colors.length]
          }
        }
      }
    ]
  }
}

// 图表点击事件处理
function handleChartClick(params) {
  const tip = `点击了${params.type}图的${params.name}${
    ['line', 'bar', 'radar'].includes(params.type) ? '%' : ''
  }，值为${params.value}${
    ['line', 'bar', 'radar'].includes(params.type) ? '%' : ''
  }`
  alert(tip)
}

const loading = ref(true)

onMounted(async () => {
  // 初始化4个图表
  lineChart = echarts.init(document.getElementById('lineChart'))
  barChart = echarts.init(document.getElementById('barChart'))
  pieChart = echarts.init(document.getElementById('pieChart'))
  radarChart = echarts.init(document.getElementById('radarChart'))

  // 先渲染空壳避免空白
  lineChart.setOption(buildLineOption({ trainings: [], dispatch: [] }))
  barChart.setOption(buildBarOption({ recruitments: [], applications: [] }))
  pieChart.setOption(buildPieOption({ borrow: [] }))
  radarChart.setOption(buildRadarOption({ serviceitem: [], reservation: [], dispatch: [] }))

  try {
    const data = await fetchAll()
    lineChart.setOption(buildLineOption(data))
    barChart.setOption(buildBarOption(data))
    pieChart.setOption(buildPieOption(data))
    radarChart.setOption(buildRadarOption(data))
  } catch (e) {
    console.error('[首页大屏] 数据加载异常', e)
  } finally {
    loading.value = false
  }

  lineChart.on('click', handleChartClick)
  barChart.on('click', handleChartClick)
  pieChart.on('click', handleChartClick)
  radarChart.on('click', handleChartClick)

  // 监听窗口大小变化，重绘图表
  const handleResize = () => {
    lineChart && lineChart.resize()
    barChart && barChart.resize()
    pieChart && pieChart.resize()
    radarChart && radarChart.resize()
  }
  window.addEventListener('resize', handleResize)

  // 存储resize处理函数以便销毁时移除
  window.__chartResizeHandler__ = handleResize
})

onBeforeUnmount(() => {
  // 组件销毁时释放ECharts实例
  if (lineChart) lineChart.dispose()
  if (barChart) barChart.dispose()
  if (pieChart) pieChart.dispose()
  if (radarChart) radarChart.dispose()

  // 移除窗口大小监听
  if (window.__chartResizeHandler__) {
    window.removeEventListener('resize', window.__chartResizeHandler__)
    delete window.__chartResizeHandler__
  }
})
</script>


<style scoped>
/* 主容器样式 */
.dashboard-container {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(400px, 1fr));
  gap: 20px;
  padding: 20px;
}

/* 图表卡片样式 */
.chart-card {
  background-color: #fff;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

/* 图表容器样式 */
.chart-container {
  width: 100%;
  height: 400px;
  background-color: #f5f7fa;
}

/* 标题样式 */
h3 {
  margin-bottom: 15px;
  color: #D4B66A;
  font-weight: 500;
}
</style>
