public class TwoPointers {

    public static void main(String[] args) {
        System.out.println(isHappy(19));
    }

    public static void test() {
        Song a = new Song("a");
        Song b = new Song("b");
        Song c = new Song("c");
        Song d = new Song("d");
        Song e = new Song("e");
        Song f = new Song("f");
        Song g = new Song("g");
        a.setNextSong(b);
        b.setNextSong(c);
        c.setNextSong(d);
        d.setNextSong(e);
        e.setNextSong(f);
        f.setNextSong(g);
        g.setNextSong(a);

        removeCycle(a);
        System.out.println(hasCycle(a));
    }

    /**
     * Linked List Problems
     */
    public static boolean hasCycle(Song head) {
        Song fast = head;
        Song slow = head;

        while(fast != null && fast.getNextSong() != null) {
            slow = slow.getNextSong();
            fast = fast.getNextSong().getNextSong();

            if(fast == slow) {
                return true;
            }
        }
        return false;
    }

    public static Song getCycleHead(Song head) {
        Song fast = head;
        Song slow = head;

        while(fast != null && fast.getNextSong() != null) {
            slow = slow.getNextSong();
            fast = fast.getNextSong().getNextSong();

            if(fast == slow) {
                slow = head;

                while(slow != fast) {
                    slow = slow.getNextSong();
                    fast = fast.getNextSong();
                }

                return fast;
            }
        }
        return fast;
    }

    public static int getCycleLength(Song head) {
        Song fast = head;
        Song slow = head;

        int length = 0;
        while(fast != null && fast.getNextSong() != null) {
            slow = slow.getNextSong();
            fast = fast.getNextSong().getNextSong();

            if(fast == slow) {
                do {
                    slow = slow.getNextSong();
                    length++;
                } while (slow != fast);
                break;
            }
        }
        return length;
    }

    public static void removeCycle(Song head) {
        Song fast = head;
        Song slow = head;

        while(fast != null && fast.getNextSong() != null) {
            slow = slow.getNextSong();
            fast = fast.getNextSong().getNextSong();

            if(fast == slow) {
                slow = head;

                if(fast == head) {
                    do {
                        slow = slow.getNextSong();
                    } while (slow.getNextSong() != fast);
                    slow.setNextSong(null);
                    return;
                }

                while(fast.getNextSong() != slow.getNextSong()) {
                    fast = fast.getNextSong();
                    slow = slow.getNextSong();
                }

                fast.setNextSong(null);
                return;
            }
        }
    }

    public static void removeNthFromTheEnd(Song head, int n) {
        Song dummy = new Song("preHead");
        dummy.setNextSong(head);

        Song fast = dummy;
        Song slow = dummy;

        for(int i=0;i<=n;i++) {
            if(fast == null)
                return;

            fast = fast.getNextSong();
        }

        while(fast != null) {
            slow = slow.getNextSong();
            fast = fast.getNextSong();
        }

        slow.setNextSong(slow.getNextSong().getNextSong());
    }

    public static void intersectionDetection() {
        // Create two linked lists that intersect at node with value 8
        ListNode commonNode = new ListNode(8);
        commonNode.next = new ListNode(9);

        ListNode list1 = new ListNode(1);
        list1.next = new ListNode(2);
        list1.next.next = new ListNode(3);
        list1.next.next.next = commonNode; // Intersection point

        ListNode list2 = new ListNode(4);
        list2.next = new ListNode(5);
        list2.next.next = commonNode; // Intersection point

        // Call the function to detect intersection
        ListNode intersection = getIntersectionNode(list1, list2);
        if (intersection != null) {
            System.out.println("The lists intersect at node with value: " + intersection.val);
        } else {
            System.out.println("The lists do not intersect.");
        }
    }

    // Function to find the intersection node
    public static ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) {
            return null; // No intersection if either list is null
        }

        // Step 1: Get the lengths of both lists
        int lenA = getLength(headA);
        int lenB = getLength(headB);

        // Step 2: Align the starting points
        ListNode longer = lenA > lenB ? headA : headB;
        ListNode shorter = lenA > lenB ? headB : headA;

        // Move the pointer of the longer list ahead by the difference in lengths
        for (int i = 0; i < Math.abs(lenA - lenB); i++) {
            longer = longer.next;
        }

        // Step 3: Traverse both lists simultaneously and check for intersection
        while (longer != null && shorter != null) {
            if (longer == shorter) {
                return longer; // Intersection found
            }
            longer = longer.next;
            shorter = shorter.next;
        }

        return null; // No intersection
    }

    // Helper function to get the length of a list
    private static int getLength(ListNode head) {
        int length = 0;
        while (head != null) {
            length++;
            head = head.next;
        }
        return length;
    }

    /**
     * Arrays/Sorted Arrays Problems
     */
    public static int[] twoSum(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while(left < right) {
            int sum = nums[left] + nums[right];
            if(sum == target) {
                return new int[]{left, right};
            }
            if(sum < target) {
                left++;
            }
            else {
                right--;
            }
        }
        return null;
    }

    public static void reverse(char[] str) {
        int left = 0;
        int right = str.length - 1;

        while (left < right) {
            // Swap the characters at left and right
            char temp = str[left];
            str[left] = str[right];
            str[right] = temp;

            // Move the pointers toward the middle
            left++;
            right--;
        }
    }

    public static int[] mergeSorted(int[] nums1, int[] nums2) {
        // Create a new array to hold the merged result
        int[] result = new int[nums1.length + nums2.length];
        int i = 0, j = 0, k = 0; // i for nums1, j for nums2, k for result

        // Merge the two arrays while there are elements in both
        while (i < nums1.length && j < nums2.length) {
            if (nums1[i] < nums2[j]) {
                result[k++] = nums1[i++];
            } else {
                result[k++] = nums2[j++];
            }
        }

        // If there are remaining elements in nums1, add them to the result
        while (i < nums1.length) {
            result[k++] = nums1[i++];
        }

        // If there are remaining elements in nums2, add them to the result
        while (j < nums2.length) {
            result[k++] = nums2[j++];
        }

        return result;
    }

    public static void moveZeroesToEnd(int[] nums) {
        int lastNonZeroIdx = 0;
        for(int i=0;i< nums.length;i++) {
            if(nums[i] != 0) {
                nums[lastNonZeroIdx++] = nums[i];
                if(lastNonZeroIdx != i)
                    nums[i] = 0;
            }
        }
    }

    /**
     * More Related Problems
     */

    public static boolean isHappy(int n) {
        return !isRepeating(n);
    }

    private static boolean isRepeating(int n) {
        int fast = n;
        int slow = n;

        while(fast != 1) {
            fast = summedSquares(summedSquares(fast));
            slow = summedSquares(slow);

            if(fast == slow)
                return true;
        }

        return false;
    }

    private static int summedSquares(int n) {
        int summedSquares = 0;
        while(n != 0) {
            int lastDigit = n % 10;
            lastDigit *= lastDigit;
            summedSquares += lastDigit;

            n /= 10;
        }
        return summedSquares;
    }
}
