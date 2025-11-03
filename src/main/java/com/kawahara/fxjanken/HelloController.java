package com.kawahara.fxjanken;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

import java.util.Random;
import java.nio.file.Path;
import java.nio.file.Paths;

public class HelloController {
    public Pane JankenPane;
    public Button buttonJanken;
    @FXML
    public Button buttonVer;

    final int ROCK = 0;
    final int SCISSORS = 1;
    final int PAPER = 2;

    String programName = "じゃんけん プログラム";
    String version = "1.0.0.0";
    String copyRight = "S.Yoshida (C) 2025";

    String pon = "  ポン  ";
    String aiko = "あいこで";
    String[] resultTable = {"あなたの負け　", "あなたの勝ち！　"};

    Path path = Paths.get("").toAbsolutePath(); //カレントディレクトリ　パス
    private final Image Rock = new Image(path + "\\Pics\\Rock.jpg");
    private final Image Scissors = new Image(path + "\\pics\\Scissors.jpg");
    private final Image Paper = new Image(path + "\\pics\\Paper.jpg");
//    private final Image Ver = new Image(path + "\\pics\\i.png");
//    ImageView iv = new ImageView(Ver);
//    buttonVer.setGraphic(iv);
    Image[] imageTable = {Rock, Scissors, Paper};

    int wonCount = 0;
    int lostCount = 0;

    void DoJanken(int you){
        int handPc = new java.util.Random().nextInt(3);
        int result = (you + 3 - handPc) % 3;    //じゃんけん結果判定
        imageYou.setImage(imageTable[you]);
        imagePC.setImage(imageTable[handPc]);
        imagePC.setVisible(true);
        imageYou.setVisible(true);
        if(result == 0){    //あいこ？
            labelPon.setText(aiko);
        }
        else{
            buttonRock.setDisable(true);
            buttonScissors.setDisable(true);
            buttonPaper.setDisable(true);
            labelPon.setDisable(true);
            labelPon.setText(pon);
            if(result == 1) //負け？
                lostCount++;
            else
                wonCount++;
            commentField.setText(resultTable[result - 1] + wonCount + " 勝、" + lostCount + " 敗");
            commentField.selectRange(commentField.getText().length(), commentField.getText().length());
            buttonJanken.requestFocus();
        }

    }
    private Random rand= new Random(); //相手の出す手をランダムに生成

    @FXML
    private ImageView imagePC;
    @FXML
    private ImageView imageYou;
    @FXML
    private Label labelPon;
    @FXML
    private Button buttonRock;
    @FXML
    private Button buttonScissors;
    @FXML
    private Button buttonPaper;
    @FXML
    private TextField commentField;
    @FXML
    protected void onJankenButtonClick() {
        buttonRock.setDisable(false);
        buttonScissors.setDisable(false);
        buttonPaper.setDisable(false);
        labelPon.setDisable(false);
        labelPon.setText(pon);
        imagePC.setVisible(false);
        imageYou.setVisible(false);
    }
    @FXML
    protected void OnRockClicked() {
        DoJanken(ROCK);
    }
    @FXML
    protected void OnScissorsClicked() {
        DoJanken(SCISSORS);
    }
    @FXML
    protected void OnPaperClicked() {
        DoJanken(PAPER);
    }

    @FXML
    protected void OnVerClicked(){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Version");
        alert.setHeaderText(programName);
        alert.setContentText("Version : " + version + "\nCopyRight : " + copyRight);
        alert.showAndWait();
    }
    @FXML
    public void initialize() {
        commentField.setText("じゃんけんゲーム開始！");
    }
}