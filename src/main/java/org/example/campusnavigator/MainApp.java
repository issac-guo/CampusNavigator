package org.example.campusnavigator;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import javafx.stage.Stage;

import java.net.URL;
import java.util.List;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Campus Navigator - Baidu Map");

        // =============================
        // 左侧地图
        // =============================
        WebView webView = new WebView();
        WebEngine webEngine = webView.getEngine();

        URL url = getClass().getResource("/web/baidu_map.html");
        if (url == null) throw new RuntimeException("Cannot find baidu_map.html");
        webEngine.load(url.toExternalForm());

        // =============================
        // 校园地点（20 个）
        // =============================
        String[] campusLocations = GraphData.NODES;

        // =============================
        // 右侧 UI 控件
        // =============================
        Label startLabel = new Label("起点");
        ComboBox<String> startBox = new ComboBox<>();
        startBox.getItems().addAll(campusLocations);

        Label endLabel = new Label("终点");
        ComboBox<String> endBox = new ComboBox<>();
        endBox.getItems().addAll(campusLocations);

        // ⭐ 新增：出行方式
        Label modeLabel = new Label("出行方式");
        ComboBox<String> modeBox = new ComboBox<>();
        modeBox.getItems().addAll("步行", "骑行");
        modeBox.setValue("步行");

        // ⭐ 新增：结果展示框
        Label resultLabel = new Label("结果：");
        TextArea resultArea = new TextArea();
        resultArea.setEditable(false);
        resultArea.setWrapText(true);
        resultArea.setPrefHeight(200);

        // 查询按钮
        Button searchBtn = new Button("查询路线");
        searchBtn.setPrefWidth(180);
        searchBtn.setStyle("-fx-background-color: #3A7AFE; -fx-text-fill: white; -fx-font-size: 14px;");

        searchBtn.setOnAction(e -> {
            String start = startBox.getValue();
            String end = endBox.getValue();
            String mode = modeBox.getValue();

            if (start != null && end != null) {

                // 1) Java 计算最短路径
                List<String> path = ShortestPath.findPath(GraphData.G, GraphData.NODES, start, end);

                // 2) 计算路径总距离
                double totalDistance = ShortestPath.computePathDistance(GraphData.G, GraphData.NODES, path);

                // 3) 根据出行方式计算时间
                double speed;
                if (mode.equals("步行")) speed = 1.39;  // m/s
                else speed = 4.17;                     // m/s (骑行)

                double timeSec = totalDistance / speed;
                double timeMin = timeSec / 60.0;

                // 4) 更新右侧文字展示区
                StringBuilder sb = new StringBuilder();
                sb.append("最短路径：\n");
                for (int i = 0; i < path.size(); i++) {
                    sb.append(path.get(i));
                    if (i != path.size() - 1) sb.append(" → ");
                }
                sb.append("\n\n总距离：").append(String.format("%.1f 米", totalDistance));
                sb.append("\n预计时间：").append(String.format("%.1f 分钟 (%s)", timeMin, mode));

                resultArea.setText(sb.toString());

                // 5) 调用前端 JS 画出高亮路径
                String jsArray = "[\"" + String.join("\",\"", path) + "\"]";
                webEngine.executeScript("searchRoutePath(" + jsArray + ");");
            }
        });

        // 右侧布局
        VBox rightPane = new VBox(15);
        rightPane.setPadding(new Insets(20));
        rightPane.setPrefWidth(300);
        rightPane.getChildren().addAll(
                startLabel, startBox,
                endLabel, endBox,
                modeLabel, modeBox,
                searchBtn,
                resultLabel, resultArea
        );
        rightPane.setStyle("-fx-background-color: #f5f5f5;");

        // 总布局
        BorderPane root = new BorderPane();
        root.setCenter(webView);
        root.setRight(rightPane);

        Scene scene = new Scene(root, 1100, 650);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
