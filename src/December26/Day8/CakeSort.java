package December26.Day8;

import java.util.*;

public class CakeSort {

    // Flip the top k cakes. Returns a NEW stack, the old one is not changed.
    static int[] flip(int[] stack, int k) {
        int[] copy = stack.clone();
        int left = 0;
        int right = k - 1;
        while (left < right) {
            int temp = copy[left];
            copy[left] = copy[right];
            copy[right] = temp;
            left++;
            right--;
        }
        return copy;
    }

    // Turn a stack into text, like "3 5 1 4 2"
    static String toText(int[] stack) {
        String text = "";
        for (int i = 0; i < stack.length; i++) {
            text = text + stack[i];
            if (i < stack.length - 1) {
                text = text + " ";
            }
        }
        return text;
    }

    // Sorted means: smallest on top, widest at the bottom
    static boolean isSorted(int[] stack) {
        for (int i = 0; i < stack.length - 1; i++) {
            if (stack[i] > stack[i + 1]) {
                return false;
            }
        }
        return true;
    }

    // ---------- METHOD 1: BRUTE FORCE (shortest answer) ----------
    static void bruteForce(int[] start) {
        System.out.println("=== Brute force ===");

        Queue<int[]> queue = new LinkedList<int[]>();
        HashMap<String, String> parent = new HashMap<String, String>();
        HashMap<String, Integer> flipUsed = new HashMap<String, Integer>();

        String startKey = toText(start);
        parent.put(startKey, null);
        queue.add(start);

        int checked = 0;
        String goalKey = null;

        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            String currentKey = toText(current);
            checked++;

            if (isSorted(current)) {
                goalKey = currentKey;
                break;
            }

            // try every possible flip
            for (int k = 2; k <= current.length; k++) {
                int[] next = flip(current, k);
                String nextKey = toText(next);
                if (!parent.containsKey(nextKey)) {
                    parent.put(nextKey, currentKey);
                    flipUsed.put(nextKey, k);
                    queue.add(next);
                }
            }
        }

        // walk backwards from the goal to collect the flips
        ArrayList<Integer> flips = new ArrayList<Integer>();
        String key = goalKey;
        while (parent.get(key) != null) {
            flips.add(flipUsed.get(key));
            key = parent.get(key);
        }
        Collections.reverse(flips);

        // replay the flips and print each step
        int[] stack = start;
        System.out.println("Start:      " + toText(stack));
        for (int i = 0; i < flips.size(); i++) {
            stack = flip(stack, flips.get(i));
            System.out.println("Flip top " + flips.get(i) + ":  " + toText(stack));
        }
        System.out.println("Fewest flips: " + flips.size());
        System.out.println("Stacks checked: " + checked);
    }

    // ---------- METHOD 2: SIMPLE METHOD (fast, not always shortest) ----------
    static void simpleMethod(int[] start) {
        System.out.println("=== Simple method ===");

        int[] stack = start.clone();
        int flipCount = 0;
        System.out.println("Start:      " + toText(stack));

        // size = how many cakes at the top are still not placed
        for (int size = stack.length; size >= 2; size--) {

            // find the biggest cake among the first "size" cakes
            int biggestPosition = 0;
            for (int i = 1; i < size; i++) {
                if (stack[i] > stack[biggestPosition]) {
                    biggestPosition = i;
                }
            }

            // already in the right place? then skip
            if (biggestPosition == size - 1) {
                continue;
            }

            // step 1: bring the biggest cake to the top
            if (biggestPosition != 0) {
                stack = flip(stack, biggestPosition + 1);
                flipCount++;
                System.out.println("Flip top " + (biggestPosition + 1) + ":  " + toText(stack));
            }

            // step 2: flip it down to its final place
            stack = flip(stack, size);
            flipCount++;
            System.out.println("Flip top " + size + ":  " + toText(stack));
        }

        System.out.println("Flips used: " + flipCount);
    }

    public static void main(String[] args) {
        // change these numbers to try your own stack (top first)
        int[] stack = {3, 5, 1, 4, 2};

        simpleMethod(stack);
        System.out.println();
        bruteForce(stack);
    }
}