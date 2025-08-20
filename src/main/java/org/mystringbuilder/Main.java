package org.mystringbuilder;

public class Main {
    public static void main(String[] args) {
        MyStringBuilder sb = new MyStringBuilder();

        System.out.println("=== Демонстрация работы с undo() ===");

        sb.append("Hello");
        System.out.println("После append('Hello'): " + sb.toString());

        sb.append(" World");
        System.out.println("После append(' World'): " + sb.toString());

        sb.append('!');
        System.out.println("После append('!'): " + sb.toString());

        sb.undo();
        System.out.println("После undo(): " + sb.toString());

        sb.undo();
        System.out.println("После undo(): " + sb.toString());

        sb.delete(2, 4);
        System.out.println("После delete(2, 4): " + sb.toString());

        sb.undo();
        System.out.println("После undo(): " + sb.toString());

        System.out.println("\n=== Проверка истории ===");
        System.out.println("Можно отменить действий: " + sb.canUndo());
    }
}