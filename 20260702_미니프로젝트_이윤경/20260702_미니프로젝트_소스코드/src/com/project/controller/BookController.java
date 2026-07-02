package com.project.controller;

import com.project.model.Book;
import com.project.model.NewBook;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BookController {
    private List<Book> list = new ArrayList<>(); 
    private static final String FILE_NAME = "books.txt";

    public void addBook(int id, String title, int discount) {
        if (discount == 0) {
            list.add(new Book(id, title));
        } else {
            list.add(new NewBook(id, title, discount));
        }
    }

    public List<Book> getList() { return list; }

    public void updateBook(int id, String newTitle) {
        for (Book b : list) {
            if (b.getId() == id) b.changeTitle(newTitle);
        }
    }

    public void deleteBook(int id) {
        list.removeIf(b -> b.getId() == id);
    }

    public void loadFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 3) {
                    String type = data[0].trim();
                    int id = Integer.parseInt(data[1].trim());
                    String title = data[2].trim();
                    
                    if (type.equals("일반도서")) {
                        addBook(id, title, 0);
                    } else if (type.equals("신간도서") && data.length == 4) {
                        String discountStr = data[3].replace("%", "").trim();
                        int discount = Integer.parseInt(discountStr);
                        addBook(id, title, discount);
                    }
                }
            }
            System.out.println("▶ [시스템] 기존 도서 데이터를 성공적으로 불러왔습니다.\n");
        } catch (IOException | NumberFormatException e) {
            // 예외 발생 시 빈 상태로 시작
        }
    }

    public void saveFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Book b : list) { 
                bw.write(b.toFileString()); 
                bw.newLine(); 
            }
        } catch (IOException e) {
            System.out.println("▶ [시스템] 파일 저장 중 오류가 발생했습니다.");
        }
    }
}