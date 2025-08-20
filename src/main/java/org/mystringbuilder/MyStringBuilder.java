package org.mystringbuilder;

import java.util.Stack;

public class MyStringBuilder {
    private char[] value;
    private int count;
    private Stack<Memento> history;

    private class Memento {
        private final char[] value;
        private final int count;

        public Memento(char[] value, int count) {
            this.value = new char[value.length];
            System.arraycopy(value, 0, this.value, 0, count);
            this.count = count;
        }

        public char[] getValue() {
            return value;
        }

        public int getCount() {
            return count;
        }
    }

    public MyStringBuilder() {
        this(16);
    }

    public MyStringBuilder(int capacity) {
        value = new char[capacity];
        count = 0;
        history = new Stack<>();
    }

    public MyStringBuilder(String str) {
        this(str.length() + 16);
        append(str);
    }

    private void saveState() {
        history.push(new Memento(value, count));
    }

    public MyStringBuilder append(String str) {
        if (str == null) {
            str = "null";
        }

        saveState();

        int len = str.length();
        ensureCapacity(count + len);

        str.getChars(0, len, value, count);
        count += len;

        return this;
    }

    public MyStringBuilder append(char c) {
        saveState();

        ensureCapacity(count + 1);
        value[count++] = c;

        return this;
    }

    public MyStringBuilder delete(int start, int end) {
        if (start < 0 || end > count || start > end) {
            throw new StringIndexOutOfBoundsException();
        }

        saveState();

        if (end < count) {
            System.arraycopy(value, end, value, start, count - end);
        }
        count -= (end - start);

        return this;
    }

    private void ensureCapacity(int minimumCapacity) {
        if (minimumCapacity > value.length) {
            int newCapacity = Math.max(value.length * 2 + 2, minimumCapacity);
            char[] newValue = new char[newCapacity];
            System.arraycopy(value, 0, newValue, 0, count);
            value = newValue;
        }
    }

    public MyStringBuilder undo() {
        if (history.isEmpty()) {
            throw new IllegalStateException("No actions to undo");
        }

        Memento previousState = history.pop();
        value = previousState.getValue();
        count = previousState.getCount();

        return this;
    }

    public int length() {
        return count;
    }

    public int capacity() {
        return value.length;
    }

    @Override
    public String toString() {
        return new String(value, 0, count);
    }

    public boolean canUndo() {
        return !history.isEmpty();
    }

    public void clearHistory() {
        history.clear();
    }
}