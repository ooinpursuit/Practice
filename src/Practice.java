public class Practice {
    public static void main(String[] args) {
//        int[] numbers = { 4, 1, 3, 5, 4, 7, 9 };
//        int[] numbers = { -1,-2,-3,-4,-5,6 };
//        System.out.println(circularArrayLoopTry(numbers));
        Song a = new Song("a");
        Song b = new Song("b");
        Song c = new Song("c");
        a.setNextSong(b);
        b.setNextSong(c);
        c.setNextSong(a);
        System.out.println("Cycle exists: "+hasCycle(a));
    }

    static boolean hasCycle(Song song) {
        Song fast = song;
        Song slow = song;

        while(fast != null && fast.getNextSong() != null) {
            slow = slow.getNextSong();
            fast = fast.getNextSong().getNextSong();

            if(fast == slow)
                return true;
        }
        return false;
    }

    public static boolean circularArrayLoopTry(int[] nums) {
        for(int i=0;i<nums.length;i++) {
            if(nums[i] == 0) {
                continue;
            }
            int slow = i;
            int fast = i;
            boolean isForward = nums[i] > 0;
            while(true) {
                slow = jumpTo(nums, slow, isForward);
                fast = jumpTo(nums, fast, isForward);
                if(fast != -1) {
                    fast = jumpTo(nums, fast, isForward);
                }

                if(slow == -1 || fast == -1 || fast == slow) {
                    break;
                }
            }
            if(slow != -1 && fast == slow) {
                return true;
            }
            int index = i;
            while(true) {
                int next = jumpTo(nums, index, nums[i] > 0);
                if(index == -1) {
                    break;
                }
                nums[index] = 0;
                index = next;
            }
        }
        return false;
    }

    public static boolean circularArrayLoop(int[] nums) {
        for(int i=0;i< nums.length;i++) {
            if(nums[i] == 0)
                continue;

            int slow = i;
            int fast = i;
            boolean isForward = nums[i] > 0;
            do {
                slow = jumpTo(nums, slow, isForward);
                fast = jumpTo(nums, fast, isForward);
                if (fast != -1) {
                    fast = jumpTo(nums, fast, isForward);
                }

            } while (fast != -1 && slow != -1 && fast != slow);

            if(fast != -1 && fast == slow) {
                return true;
            }

            int index = i;
            while(true) {
                int next = jumpTo(nums, index, nums[i] > 0);
                if(next == -1)
                    break;
                nums[index] = 0;
                index = next;
            }
        }
        return false;
    }

    public static int jumpTo(int[] nums, int idx, boolean isForward) {
        boolean direction = nums[idx] > 0;
        if(direction != isForward)
            return -1;

        int jumpIdx = (idx + nums[idx] + nums.length) % nums.length;
        if(jumpIdx == idx)
            return -1;

        return jumpIdx;
    }

    public static boolean circularArrayLoop2(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) continue; // already visited

            int slow = i;
            int fast = i;
            boolean isForward = nums[i] > 0;

            while (true) {
                slow = nextIndex(nums, slow, isForward);
                fast = nextIndex(nums, fast, isForward);
                if (fast != -1) {
                    fast = nextIndex(nums, fast, isForward);
                }

                if (slow == -1 || fast == -1 || slow == fast) break;
            }

            if (slow != -1 && slow == fast) return true;

            // Mark all elements in the path as 0 (visited)
            int index = i;
            while (true) {
                int next = nextIndex(nums, index, nums[i] > 0);
                if (next == -1) break;
                nums[index] = 0;
                index = next;
            }
        }

        return false;
    }

    private static int nextIndex(int[] nums, int current, boolean isForward) {
        boolean direction = nums[current] > 0;
        if (direction != isForward) return -1; // mixed direction

        int next = (current + nums[current]) % nums.length;
        if (next < 0) next += nums.length;

        if (next == current) return -1; // 1-element loop
        return next;
    }

}