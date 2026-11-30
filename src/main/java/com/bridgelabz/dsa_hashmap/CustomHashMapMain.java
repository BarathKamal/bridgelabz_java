package com.bridgelabz.dsa_hashmap;

class CustomHashMap {
    private BucketLinkedList[] buckets;

    public CustomHashMap() {
        buckets = new BucketLinkedList[16];
    }

    private class CustomEntry {
        private int key;
        private String value;
        private CustomEntry next;

        public CustomEntry(int key, String value) {
            this.key = key;
            this.value = value;
        }

        public int getKey() {
            return key;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }

        public CustomEntry getNext() {
            return next;
        }

        public void setNext(CustomEntry entry) {
            this.next = entry;
        }
    }

    private class BucketLinkedList {
        CustomEntry head;

        public CustomEntry getEntry(int key) {
            if (head == null) {
                return null;
            }

            CustomEntry curr = head;
            while (curr != null) {
                if (curr.getKey() == key) {
                    return curr;
                }
                curr = curr.getNext();
            }

            return null;
        }

        public void insertEntry(CustomEntry entry) {
            entry.setNext(head);
            head = entry;
        }

        public void deleteEntry(int key) {
            if (head == null) {
                System.out.println("No entry exist with the given key " + key + "!");
                return;
            }

            if (head.getKey() == key) {
                head = head.getNext();
                return;
            }

            CustomEntry curr = head;
            while (curr.getNext() != null) {
                if (curr.getNext().getKey() == key) {
                    curr.setNext(curr.getNext().getNext());
                    return;
                }
                curr = curr.getNext();
            }

            System.out.println("No entry esxist with the given key " + key + "!");
        }
    }

    private int customHashCode(int key) {
        int hashCode = key % 16;
        return hashCode;
    }

    public void put(int key, String newValue) {
        int hashCode = customHashCode(key);
        BucketLinkedList bucketLinkedList = buckets[hashCode];
        CustomEntry entry = bucketLinkedList.getEntry(key);

        if (entry != null) {
            entry.setValue(newValue);
            return;
        }

        CustomEntry newEntry = new CustomEntry(key, newValue);
        bucketLinkedList.insertEntry(newEntry);
    }

    public String get(int key) {
        int hashCode = customHashCode(key);
        BucketLinkedList bucketLinkedList = buckets[hashCode];
        CustomEntry entry = bucketLinkedList.getEntry(key);

        if (entry != null) {
            return entry.getValue();
        }
        return null;
    }

    public void remove(int key) {
        int hashCode = customHashCode(key);
        BucketLinkedList bucketLinkedList = buckets[hashCode];
        bucketLinkedList.deleteEntry(key);
    }
}

public class CustomHashMapMain {
    public static void main(String[] args) {
        CustomHashMap map = new CustomHashMap();

        map.put(10, "A");
        map.put(20, "B");
        map.put(30, "C");

        System.out.println("Key (" + 10 + ") has value " + map.get(10));
        System.out.println("Key (" + 20 + ") has value " + map.get(20));
        System.out.println("Key (" + 30 + ") has value " + map.get(30));

    }
}
