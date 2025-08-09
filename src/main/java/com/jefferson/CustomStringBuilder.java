package com.jefferson;

import java.util.Deque;
import java.util.LinkedList;

public class CustomStringBuilder {

    private StringBuilder stringBuilder;

    private final Deque<Snapshot> snapshots = new LinkedList<>();

    private int snapshotsCapacity = 10;

    public CustomStringBuilder() {
        stringBuilder = new StringBuilder();
    }

    public CustomStringBuilder(String initial) {
        stringBuilder = new StringBuilder(initial);
    }

    private record Snapshot(String state) {}

    private void clearOldSnapshots() {
        while(snapshots.size() > snapshotsCapacity) {
            snapshots.pollFirst();
        }
    }

    private void addSnapshot() {
        snapshots.addLast(new Snapshot(stringBuilder.toString()));
        clearOldSnapshots();
    }

    public int getSnapshotsCapacity() {
        return snapshotsCapacity;
    }

    public void setSnapshotsCapacity(int capacity) {
        snapshotsCapacity = capacity;
    }

    public int compareTo(CustomStringBuilder other) {
        return stringBuilder.compareTo(other.stringBuilder);
    }

    //StringBuilder toString() creates String via new, so String pool is unaffected

    public CustomStringBuilder append(String str) {
        addSnapshot();
        stringBuilder.append(str);

        return this;
    }

    public CustomStringBuilder append(char[] str) {
        addSnapshot();
        stringBuilder.append(str);

        return this;
    }

    //all the other appends works the same

    public CustomStringBuilder delete(int start, int end) {
        addSnapshot();
        stringBuilder.delete(start, end);

        return this;
    }

    public CustomStringBuilder deleteCharAt(int index) {
        addSnapshot();
        stringBuilder.deleteCharAt(index);

        return this;
    }

    public CustomStringBuilder replace(int start, int end, String str) {
        addSnapshot();
        stringBuilder.replace(start, end, str);

        return this;
    }

    public CustomStringBuilder insert(int index, char[] str, int offset,
                                      int len) {
        addSnapshot();
        stringBuilder.insert(index, str, offset, len);

        return this;
    }

    public CustomStringBuilder insert(int offset, String str) {
        addSnapshot();
        stringBuilder.insert(offset, str);

        return this;
    }

    public CustomStringBuilder insert(int offset, char[] str) {
        addSnapshot();
        stringBuilder.insert(offset, str);

        return this;
    }

    public int indexOf(String str) {
        return stringBuilder.indexOf(str);
    }

    public int indexOf(String str, int fromIndex) {
        return stringBuilder.indexOf(str, fromIndex);
    }

    public int lastIndexOf(String str) {
        return stringBuilder.lastIndexOf(str);
    }

    public int lastIndexOf(String str, int fromIndex) {
        return stringBuilder.lastIndexOf(str, fromIndex);
    }

    public CustomStringBuilder reverse() {
        addSnapshot();
        stringBuilder.reverse();

        return this;
    }

    public String toString() {
        return stringBuilder.toString();
    }

    public CustomStringBuilder undo() {
        Snapshot last = snapshots.pollLast();

        if(last != null) {
            stringBuilder = new StringBuilder(last.state);
        }

        return this;
    }
}
