package com.project.view;

import com.project.controller.BookController;
import com.project.model.Book;
import java.util.List;
import java.util.Scanner;

public class BookView {
    private BookController controller;
    private Scanner sc;

    public BookView(BookController controller) {
        this.controller = controller;
        this.sc = new Scanner(System.in);
    }

    public void startMenu() {
        boolean run = true;
        while (run) {
            System.out.print("1.도서등록 2.전체조회 3.도서수정 4.도서삭제 5.저장종료 ▶ 선택: ");
            int menu = Integer.parseInt(sc.nextLine());

            switch (menu) {
                case 1:
                    Register();
                    break;
                case 2:
                    DisplayAll();
                    break;
                case 3:
                    Update();
                    break;
                case 4:
                    Delete();
                    break;
                case 5:
                    controller.saveFile();
                    System.out.println("▶ 데이터를 books.txt에 저장했습니다. 프로그램을 종료합니다.");
                    run = false;
                    break;
                default:
                    System.out.println("▶ 잘못된 선택입니다. 다시 선택해주세요.\n");
            }
        }
    }

    private void Register() {
        try {
            System.out.print("ID 입력: ");
            int id = Integer.parseInt(sc.nextLine());
            System.out.print("제목 입력: ");
            String title = sc.nextLine();
            System.out.print("할인율 입력(일반도서면 0): ");
            int discount = Integer.parseInt(sc.nextLine());

            controller.addBook(id, title, discount);
            System.out.println("▶ 등록 성공!\n");
        } catch (NumberFormatException e) {
            System.out.println("▶ [입력 오류] 숫자를 정확히 입력해주세요.\n");
        }
    }

    private void DisplayAll() {
        List<Book> list = controller.getList();
        System.out.println("\n--- 도서 목록 ---");
        for (Book b : list) {
            System.out.println(b.getInformation());
        }
        System.out.println(); 
    }

    private void Update() {
        try {
            System.out.print("수정할 도서 ID: ");
            int updateId = Integer.parseInt(sc.nextLine());
            System.out.print("변경할 새 제목: ");
            String newTitle = sc.nextLine();

            controller.updateBook(updateId, newTitle);
            System.out.println("▶ 수정 성공!\n");
        } catch (NumberFormatException e) {
            System.out.println("▶ [입력 오류] 숫자를 정확히 입력해주세요.\n");
        }
    }

    private void Delete() {
        try {
            System.out.print("삭제할 도서 ID: ");
            int deleteId = Integer.parseInt(sc.nextLine());

            controller.deleteBook(deleteId);
            System.out.println("▶ 삭제 성공!\n");
        } catch (NumberFormatException e) {
            System.out.println("▶ [입력 오류] 숫자를 정확히 입력해주세요.\n");
        }
    }
}