public class ArrayBag {
    private String[] bag;
    private int numberOfEntries;

    public ArrayBag(int capacity) {
        bag = new String[capacity];
        numberOfEntries = 0;
    }

    public boolean addNewEntry(String newEntry) {
        if (numberOfEntries >= bag.length) return false;
        bag[numberOfEntries++] = newEntry;
        return true;
    }

    public boolean remove(String entry) {
        for (int i = 0; i < numberOfEntries; i++) {
            if (bag[i].equals(entry)) {
                bag[i] = bag[numberOfEntries - 1]; // replace with last entry
                bag[numberOfEntries - 1] = null;
                numberOfEntries--;
                return true;
            }
        }
        return false;
    }

    public int getFrequencyOf(String entry) {
        int count = 0;
        for (int i = 0; i < numberOfEntries; i++) {
            if (bag[i].equals(entry)) count++;
        }
        return count;
    }

    public int getCurrentSize() {
        return numberOfEntries;
    }

    public String toString() {
        String result = "Bag contents:\n";
        for (int i = 0; i < numberOfEntries; i++) {
            result += bag[i] + "\n";
        }
        return result;
    }
}
