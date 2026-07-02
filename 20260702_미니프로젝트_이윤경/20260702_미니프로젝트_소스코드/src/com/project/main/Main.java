package com.project.main;

import com.project.controller.BookController;
import com.project.view.BookView;

public class Main {
    public static void main(String[] args) {
        // 1. 핵심 컨트롤러 생성
        BookController controller = new BookController();

        // 2. 프로그램 시작 전 파일에서 데이터를 읽어와 Model에 탑재
        controller.loadFile();

        // 3. 화면을 담당할 View 생성 (컨트롤러를 주입받아 연결)
        BookView view = new BookView(controller);

        // 4. 오직 View를 통해서만 프로그램 화면이 시작됨
        view.startMenu();
    }
}