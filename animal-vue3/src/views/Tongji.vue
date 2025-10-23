<script setup lang="ts">
import * as echarts from 'echarts';
import {getAllStadiumEcharts,getSellCountEcharts} from "@/api/animal";
import {onMounted, ref} from "vue";
const getFirst = async ()=>{


  var chartDom = document.getElementById('main');
  var myChart = echarts.init(chartDom);
 let res = await  getAllStadiumEcharts()

 const  option = ref({
    backgroundColor: '#2c343c',
    title: {
      text: '各场馆动物数量一览图',
      left: 'center',
      top: 20,
      textStyle: {
        color: '#ccc'
      }
    },
    tooltip: {
      trigger: 'item'
    },
    visualMap: {
      show: false,
      min: 0,
      max: 10,
      inRange: {
        colorLightness: [0, 1]
      }
    },
    series: [
      {
        name: 'Access From',
        type: 'pie',
        radius: '55%',
        center: ['50%', '50%'],
        data: [],
        roseType: 'radius',
        label: {
          color: 'rgba(255, 255, 255, 0.3)'
        },
        labelLine: {
          lineStyle: {
            color: 'rgba(255, 255, 255, 0.3)'
          },
          smooth: 0.2,
          length: 10,
          length2: 20
        },
        itemStyle: {
          color: '#c23531',
          shadowBlur: 200,
          shadowColor: 'rgba(0, 0, 0, 0.5)'
        }

      }
    ]
  });
  option.value.series[0].data =  res.data.data
  console.log(res.data.data)
   myChart.setOption(option.value);
}
const getSecond = ()=>{
  let chartDom = document.getElementById('second');
  let myChart = echarts.init(chartDom);


  const  option = ref({
    title:{
      text:"售票统计图"
    },
    tooltip: {
      trigger: 'item'
    },
    xAxis: {
      type: 'category',
      data: []
    },
    yAxis: {
      type: 'value',
      tooltip:{
        show:true
      }
    },
    series: [
      {
        data: [],
        type: 'bar'
      }
    ]
  });
  getSellCountEcharts().then(res=>{
    res.data.data.forEach(x=>{
      option.value.xAxis.data.push(x.name)
      option.value.series[0].data.push(x.value)
    })
    option.value && myChart.setOption(option.value);
  })

}
onMounted(()=>{
  getFirst()
  getSecond()
})
</script>

<template>
  <div>
    <el-row :gutter="50">
      <el-col :span="12">
        <div id="main" style="width: 100%;height: 700px"></div>
      </el-col>
      <el-col :span="12">
        <div id="second" style="width: 100%;height: 700px"></div>
      </el-col>
    </el-row>
  </div>
</template>

<style scoped>

</style>