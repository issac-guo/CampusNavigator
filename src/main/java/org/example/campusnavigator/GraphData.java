package org.example.campusnavigator;

import java.util.HashMap;
import java.util.Map;

public class GraphData {

    // 20 个校园地点
    public static final String[] NODES = {
            "图书馆","J楼","AJ楼","BJ楼","CJ楼","HB楼","钱伟长楼","外国语楼",
            "尔美楼","益新楼","足球场","美术学院","游泳馆","水秀楼","西门",
            "东门","南门","北门","未来技术学院","篮球场"
    };

    // 经纬度
    public static final double[][] COORDS = {
            {121.398817,31.322513}, // 图书馆
            {121.400461,31.321083}, // J楼
            {121.403169,31.319680}, // AJ楼
            {121.402886,31.320151}, // BJ楼
            {121.402521,31.320570}, // CJ楼
            {121.403496,31.322097}, // HB楼
            {121.401871,31.320811}, // 钱伟长楼
            {121.401070,31.320020}, // 外国语楼
            {121.397900,31.324954}, // 尔美楼
            {121.395731,31.321727}, // 益新楼
            {121.394954,31.319387}, // 足球场
            {121.40,31.32},         // 美术学院
            {121.400539,31.325200}, // 游泳馆
            {121.402403,31.322177}, // 水秀楼
            {121.394247,31.320970}, // 西门
            {121.403577,31.324130}, // 东门
            {121.402427,31.317658}, // 南门
            {121.395862,31.326006}, // 北门
            {121.394229,31.325569}, // 未来技术学院
            {121.394524,31.323775}  // 篮球场
    };

    // 名字映射到 index
    public static final Map<String, Integer> indexMap = new HashMap<>();

    // 邻接矩阵 G
    public static final double[][] G = new double[20][20];

    // 计算两点间距离（米）
    private static double dist(double lon1,double lat1,double lon2,double lat2){
        double R = 6378137;
        double dlat = Math.toRadians(lat2 - lat1);
        double dlon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dlat/2)*Math.sin(dlat/2)
                + Math.cos(Math.toRadians(lat1))*Math.cos(Math.toRadians(lat2))
                * Math.sin(dlon/2)*Math.sin(dlon/2);
        return 2 * R * Math.asin(Math.sqrt(a));
    }

    static {
        // init index map
        for(int i=0;i<NODES.length;i++){
            indexMap.put(NODES[i], i);
        }

        // init G with infinity
        for(int i=0;i<20;i++){
            for(int j=0;j<20;j++){
                G[i][j] = Double.POSITIVE_INFINITY;
            }
            G[i][i] = 0;
        }

        // 定义 27 条边
        String[][] edges = {
                {"北门","未来技术学院"},
                {"未来技术学院","篮球场"},
                {"篮球场","益新楼"},
                {"篮球场","西门"},
                {"西门","益新楼"},
                {"西门","足球场"},
                {"北门","尔美楼"},
                {"尔美楼","图书馆"},
                {"图书馆","益新楼"},
                {"尔美楼","游泳馆"},
                {"游泳馆","东门"},
                {"图书馆","水秀楼"},
                {"图书馆","J楼"},
                {"水秀楼","HB楼"},
                {"东门","HB楼"},
                {"南门","AJ楼"},
                {"AJ楼","BJ楼"},
                {"BJ楼","CJ楼"},
                {"南门","外国语楼"},
                {"南门","美术学院"},
                {"外国语楼","J楼"},
                {"外国语楼","钱伟长楼"},
                {"钱伟长楼","水秀楼"},
                {"CJ楼","HB楼"},
                {"美术学院","J楼"},
                {"美术学院","外国语楼"},
                {"J楼","钱伟长楼"},
                {"南门","足球场"}
        };

        // 填充 G
        for(String[] e : edges){
            int a = indexMap.get(e[0]);
            int b = indexMap.get(e[1]);
            double[] pa = COORDS[a];
            double[] pb = COORDS[b];
            double d = dist(pa[0], pa[1], pb[0], pb[1]);
            G[a][b] = d;
            G[b][a] = d;
        }
    }
}

