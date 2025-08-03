import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamWriter;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Imported {
    /*
  Given a list of integers, find out all the numbers starting with 1 using Stream functions?
   */
    public static List<Integer> startsWithOne() {
        List<Integer> integers = new ArrayList<>();
        integers.add(1);
        integers.add(23);
        integers.add(13);
        integers.add(14);
        integers.add(5);
        integers.add(22);
        return integers.stream().filter(integer -> String.valueOf(integer).startsWith("1")).toList();
    }
    public static int reverseNum(int number) {
        int reverse = 0;
        int firstDigit = 0;
        while(number != 0) {
            int lastDigit = number % 10;
            reverse = reverse * 10 + lastDigit;
            firstDigit = number;
            number /= 10;
        }

        System.out.println("firstDigit: "+firstDigit);
        return reverse;
    }

    public static boolean circularArrayLoop2(int[] nums) {
        int n = nums.length;

        for(int i=0;i<n;i++) {
            if(nums[i] == 0)
                continue;

            int slow = i;
            int fast = i;
            boolean isForward = nums[i] > 0;
            while(true) {
                slow = moveTo(nums, slow, isForward);
                fast = moveTo(nums, fast, isForward);

                if(fast != -1) {
                    fast = moveTo(nums, fast, isForward);
                }

                if(slow == -1 || fast == -1 || slow == fast) break;
            }

            if(slow != -1 && slow == fast) return true;

            int index = i;
            while(true) {
                int next = moveTo(nums, index, nums[index] > 0);
                if(next == -1) break;
                nums[index] = 0;
                index = next;
            }
        }
        return false;
    }

    public static int moveTo(int[] nums, int index, boolean isForward) {
        int n = nums.length;
        boolean direction = nums[index] > 0;

        if(isForward != direction) return -1;

        int next = ((index + nums[index]) % n + n) % n;

        if(next == index) return -1;

        return next;
    }

    public static boolean circularArrayLoop(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) continue; // already visited

            int slow = i, fast = i;
            boolean isForward = nums[i] > 0;

            while (true) {
                slow = nextIndex(nums, slow, isForward);
                fast = nextIndex(nums, fast, isForward);
                if (fast != -1) {
                    fast = nextIndex(nums, fast, isForward);
                }

                if (slow == -1 || fast == -1 || slow == fast) break;
            }

            if (slow != -1 && slow == fast) {
                return true; // valid cycle found
            }

            // Mark all nodes visited in this run as 0 to avoid revisiting
            int index = i;
            while (true) {
                int next = nextIndex(nums, index, nums[index] > 0);
                if (next == -1) break;
                nums[index] = 0;
                index = next;
            }
        }

        return false;
    }

    // Safely compute next index and handle direction change & single-element loop
    private static int nextIndex(int[] nums, int current, boolean isForward) {
        boolean direction = nums[current] > 0;
        if (isForward != direction) return -1; // direction changed

        int n = nums.length;
        int next = ((current + nums[current]) % n + n) % n; // safe wrap
        if (next == current) return -1; // self-loop
        return next;
    }

    /**
     *
     * nums = [2, -1, 1, 2, 2]
     *          ↑   ↑  ↑  ↑  ↑
     *         i=0  1  2  3  4
     */
    public static boolean circularArrayLoopTry(int[] nums) {
        int slow = 0;
        int fast = 0;
        int sign = nums[0] > 0 ? 1 : -1;
        int len = nums.length;

        for(int i=0;i<len;i++) {
            while(fast >= 0 && nums[fast] != 0) {
                slow = jumpTo(slow, nums);
                fast = jumpTo(jumpTo(fast, nums), nums);

                if(slow == fast) {

                    int length = 1;
                    while(fast != slow && nums[fast] != 0) {
                        slow = jumpTo(slow, nums);
                        fast = jumpTo(fast, nums);
                        length++;
                    }
                    if(length > 1) {
                        return true;
                    }
                    break;
                }
            }
        }
        return false;
    }

    /**
     *
     * nums = [2, -1, 1, 2, 2]
     *          ↑   ↑  ↑  ↑  ↑
     *         i=0  1  2  3  4
     */
    public static int jumpTo(int from, int[] nums) {
        int curVal = nums[from];
        int len = nums.length;
        if(curVal < 0) {
            return (from + curVal + len) % len;
        }
        return (from + curVal) % len;
    }

    public static boolean isHappy(int number) {
        return !isRepeating(number);
    }

    public static int summedSquares(int number) {
        int summedSquares = 0;
        while(number != 0) {
            int lastDigit = number % 10;
            int squared = lastDigit * lastDigit;
            summedSquares += squared;
            number /= 10;
        }
        return summedSquares;
    }

    public static boolean isRepeating(int number) {
        int slow = number;
        int fast = number;

        while(fast != 1) {
            slow = summedSquares(slow);
            fast = summedSquares(summedSquares(fast));

            if(fast == slow) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasCycle(Song head) {
        Song slow = head;
        Song fast = head;

        while(fast != null && fast.getNextSong() != null) {
            slow = slow.getNextSong();
            fast = fast.getNextSong().getNextSong();

            if(slow == fast) {
                return true;
            }
        }
        return false;
    }

    public static int reverse(int number) {
        int reversed = 0;
        while(number != 0) {
            int lastDigit = number % 10;
            reversed = reversed * 10 + lastDigit;
            number /= 10;
        }
        return reversed;
    }

    public static int reverseNumber(int n) {
        int reversed = 0;
        while(n != 0) {
            int digit = n % 10;
            reversed = reversed * 10 + digit;
            n /=10;
        }
        return reversed;
    }

    public static void testTwoPointers() {
        Song first = new Song("a");
        Song second = new Song("b");
        Song third = new Song("too many nights");

        first.setNextSong(second);
        second.setNextSong(third);
        third.setNextSong(null);


        System.out.println(lengthOfCycle(first));
    }

    public static void removeCycle(Song head) {
        Song slow = head;
        Song fast = head;

        while(fast != null && fast.getNextSong() != null) {
            slow = slow.getNextSong();
            fast = fast.getNextSong().getNextSong();


            if(fast == slow) {
                slow = head;
                Song tail = fast;
                while(fast != slow) {
                    tail = fast;
                    fast = fast.getNextSong();
                    slow = slow.getNextSong();
                }
                tail.setNextSong(null);
                return;
            }
        }
    }

    public static int lengthOfCycle(Song head) {
        Song slow = head;
        Song fast = head;

        while(fast != null && fast.getNextSong() != null) {
            slow = slow.getNextSong();
            fast = fast.getNextSong().getNextSong();

            if(fast == slow) {
                int iterations = 1;
                slow = slow.getNextSong();

                while(fast != slow) {
                    iterations++;
                    slow = slow.getNextSong();
                }

                return iterations;
            }
        }
        return 0;
    }

    public static Song headOfCycle(Song head) {
        Song slow = head;
        Song fast = head;

        while(fast != null && fast.getNextSong() != null) {
            slow = slow.getNextSong();
            fast = fast.getNextSong().getNextSong();

            if(fast == slow) {
                slow = head;
                while(slow != fast) {
                    slow = slow.getNextSong();
                    fast = fast.getNextSong();
                }
                return slow;
            }
        }
        return null;
    }

    public static void canTravelTest() {
        boolean[][] gameMatrix = {
                {false, true,  true,  false, false, false},
                {true,  true,  true,  false, false, false},
                {true,  true,  true,  true,  true,  true},
                {false, true,  true,  false, true,  true},
                {false, true,  true,  true,  false, true},
                {false, false, false, false, false, false},
        };

        System.out.println(canTravelTo(gameMatrix, 3, 2, 6, 2));
    }

    public static void multiDArr() {
        int[][][][] twoDArray = new int[4][4][4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                int twoDStartVal = j + i;
                for (int k = 0; k < 4; k++) {
                    int threeDStartVal = k + j;
                    for (int l = 0; l < 4; l++) {
                        twoDArray[i][j][k][l] = threeDStartVal++;
                    }
                }
            }
        }
    }

    public static boolean canTravelTo(
            boolean[][] gameMatrix, int fromRow, int fromColumn, int toRow, int toColumn) {
        int numRows = gameMatrix.length;
        int numCols = gameMatrix[0].length;

        // Step 1: Check bounds
        if (!inBounds(fromRow, fromColumn, numRows, numCols) || !inBounds(toRow, toColumn, numRows, numCols)) {
            return false;
        }
        boolean startIndex = gameMatrix[fromRow][fromColumn];
        boolean finishIndex = gameMatrix[toRow][toColumn];
        boolean noWayRow = false;
        boolean noWayCol = false;
        while(toRow - fromRow != 0 || toColumn - fromColumn != 0) {
            int rowChange = toRow - fromRow;
            int colChange = toColumn - fromColumn;
            if(rowChange > 0) {
                if(gameMatrix[fromRow + 1][fromColumn]) {
                    fromRow++;
                } else {
                    noWayRow = true;
                }
            } else if(rowChange < 0) {
                if(gameMatrix[fromRow - 1][fromColumn]) {
                    fromRow--;
                } else {
                    noWayRow = true;
                }
            }

            if(colChange > 0) {
                if(gameMatrix[fromRow][fromColumn + 1]) {
                    fromColumn++;
                } else {
                    noWayCol = true;
                }
            } else if(colChange < 0) {
                if(gameMatrix[fromRow][fromColumn - 1]) {
                    fromColumn--;
                } else {
                    noWayCol = true;
                }
            }
            boolean reached = fromRow == toRow && fromColumn == toColumn;
            if(!reached && ((noWayRow && noWayCol) || (rowChange == 0 && noWayCol) || (colChange == 0 && noWayRow))) {
                return false;
            }
        }
        return true;
    }

    private static boolean inBounds(int row, int col, int numRows, int numCols) {
        return row >= 0 && row < numRows && col >= 0 && col < numCols;
    }

    /**
     * {false₀₀, true₀₁,  true₀₂,  false₀₃, false₀₄, false₀₅},
     * {true₁₀,  true₁₁,  true₁₂,  false₁₃, false₁₄, false₁₅},
     * {true₂₀,  true₂₁,  true₂₂,  true₂₃,  true₂₄,  true₂₅},
     * {false₃₀, true₃₁,  true₃₂,  false₃₃, true₃₄,  true₃₅},
     * {false₄₀, true₄₁,  true₄₂,  true₄₃,  false₄₄, true₄₅},
     * {false₅₀, false₅₁, false₅₂, false₅₃, false₅₄, false₅₅}
     * @param gameMatrix
     * @param fromRow
     * @param fromColumn
     * @param toRow
     * @param toColumn
     * @return
     */
    public static boolean canTravelTo2(
            boolean[][] gameMatrix, int fromRow, int fromColumn, int toRow, int toColumn) {
        boolean startIndex = gameMatrix[fromRow][fromColumn];
        boolean finishIndex = gameMatrix[toRow][toColumn];
        String rowDirection = "noChange";
        String colDirection = "noChange";
        boolean noWayRow = false;
        boolean noWayCol = false;
        while(toRow - fromRow != 0 || toColumn - fromColumn != 0) {
            int rowChange = toRow - fromRow;
            int colChange = toColumn - fromColumn;
            if(rowChange > 0) {
                if(gameMatrix[fromRow + 1][fromColumn]) {
                    fromRow++;
                    rowDirection = "down";
                } else {
                    noWayRow = true;
                    rowDirection = "noChange";
                }
            } else if(rowChange < 0) {
                if(gameMatrix[fromRow - 1][fromColumn]) {
                    fromRow--;
                    rowDirection = "up";
                } else {
                    noWayRow = true;
                    rowDirection = "noChange";
                }
            } else {
                rowDirection = "noChange";
            }

            if(colChange > 0) {
                if(gameMatrix[fromRow][fromColumn + 1]) {
                    fromColumn++;
                    colDirection = "right";
                } else {
                    noWayCol = true;
                    colDirection = "noChange";
                }
            } else if(colChange < 0) {
                if(gameMatrix[fromRow][fromColumn - 1]) {
                    fromColumn--;
                    colDirection = "left";
                } else {
                    noWayCol = true;
                    colDirection = "noChange";
                }
            } else {
                colDirection = "noChange";
            }
            boolean reached = fromRow == toRow && fromColumn == toColumn;
            if(!reached && ((noWayRow && noWayCol) || (rowChange == 0 && noWayCol) || (colChange == 0 && noWayRow))) {
                return false;
            }
            System.out.println("rowDirection: "+rowDirection);
            System.out.println("colDirection: "+colDirection);
            System.out.println("change: "+fromRow+","+fromColumn);
        }
//    System.out.println("end: "+fromRow+","+fromColumn);
//    while(fromRow <= toRow) {
//      System.out.println(fromRow++);
//    }
        return true;
    }

    public static int[] simulate(int[] entries, int s) {
        try {
            int n = entries.length;
            for (int i = 0; i < n; i++) {
                if (i >= s && i < (n - s)) {
                    entries[i] = -1;
                }
            }
            return entries;
        } catch (Exception ex) {
            throw new UnsupportedOperationException("Waiting to be implemented.");
        }
    }

    public static double calculateFinalSpeed(double initialSpeed, int[] inclinations) {
        return initialSpeed - IntStream.of(inclinations).sum();
    }

    public static int[] simulate2(int[] entries, int s) {
        if (entries.length < s) {
            throw new UnsupportedOperationException("Waiting to be implemented.");
        }
        for (int j = 0; j < entries.length; j = j + s + 1) {
            int window = j + s;
            if (window > entries.length) {
                break;
            }
            for (int i = j; i < window; i++) {
                entries[i] = -1;
            }
        }
        return entries;
    }

    public static String[] uniqueNames(String[] names1, String[] names2) {
        Stream.of(names1, names2).flatMap(Arrays::stream).distinct().toList().toArray(new String[0]);
        try {
            return Stream.of(Arrays.asList(names1), Arrays.asList(names2))
                    .flatMap(Collection::stream)
                    .distinct()
                    .toList()
                    .toArray(new String[0]);
        } catch (Exception ex) {
            throw new UnsupportedOperationException("Waiting to be implemented.");
        }
    }

    public static void minimalNumberOfPackagesTestCases() {
        System.out.println(minimalNumberOfPackages(13, 3, 10)); // 3 // 3
        System.out.println(minimalNumberOfPackages(13, 2, 3)); // 5 // 5
        System.out.println(minimalNumberOfPackages(13, 2, 2)); // -1 // -1
        System.out.println(minimalNumberOfPackages(13, 1, 8)); // 9 // 9
        System.out.println(minimalNumberOfPackages(13, 1, 7)); // -1 // -1
        System.out.println(minimalNumberOfPackages(0, 5, 5)); // 0 // 0
        System.out.println(minimalNumberOfPackages(1, 5, 0)); // 1 // 1
        System.out.println(minimalNumberOfPackages(6, 1, 1)); // 2 // 2
        System.out.println(minimalNumberOfPackages(6, 1, 0)); // -1 // -1
        System.out.println(minimalNumberOfPackages(6, 2, 0)); // 2 // 2
        System.out.println(minimalNumberOfPackages(16, 3, 0)); // -1 // -1
        System.out.println(minimalNumberOfPackages(16, 2, 1)); // -1 // -1
        System.out.println(minimalNumberOfPackages(6, 2, 0)); // 2 // 2
        System.out.println(minimalNumberOfPackages(6, 1, 2)); // 2 // 2
        System.out.println(minimalNumberOfPackages(16, 4, 1)); // 4 // 4
        System.out.println(minimalNumberOfPackages(1, 1, 1)); // 1 // 1
    }

    public static long minimalNumberOfPackages(
            long items, long availableLargePackages, long availableSmallPackages) {
        if (items == 0) return 0;

        long totalCap = availableLargePackages * 5 + availableSmallPackages;
        if (items < 0 || availableLargePackages <= 0 && availableSmallPackages <= 0 || totalCap < items)
            return -1;

        long largeRequirements = (long) Math.ceil(items / 5.0);
        long lowestLargeRequirements = (long) Math.floor(items / 5.0);
        long offsetReq = items % 5;

        if (largeRequirements <= availableLargePackages) {
            if (offsetReq == 1 && availableSmallPackages >= 1) return lowestLargeRequirements + 1;
            return largeRequirements;
        } else if (items <= availableSmallPackages) {
            return availableSmallPackages;
        } else {
            long smallRequirements = items - availableLargePackages * 5;
            return availableLargePackages + smallRequirements;
        }
    }

    public static long minimumPackages(
            long items, long availableLargePackages, long availableSmallPackages) {
        // Use as many large packages as possible
        long maxLargeNeeded = items / 5;
        long largeUsed = Math.min(maxLargeNeeded, availableLargePackages);

        long remainingItems = items - (largeUsed * 5);

        // Now use small packages for remaining items
        if (remainingItems > availableSmallPackages) {
            return -1; // Not enough small packages to cover the remainder
        }

        long totalPackagesUsed = largeUsed + remainingItems; // remainingItems == small packages needed
        return totalPackagesUsed;
    }

    public final int finalCheck(String number) {
        return Integer.parseInt(number);
    }

    public String finalCheck(int number) {
        return String.valueOf(number);
    }

    public static void test() {
        String dateStr = "2025-02-20";
        System.out.println(LocalDateTime.parse(dateStr));
    }

    public static void test1() {
        String dateStr = "Thu Oct 17 00:00:00 IST 2024";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEE MMM dd HH:mm:ss z yyyy");
        LocalDateTime localDateTime = LocalDateTime.parse(dateStr, formatter);
        ZonedDateTime zonedDateTime = LocalDateTime.parse(dateStr, formatter).atZone(ZoneId.of("UTC"));
        System.out.println(LocalDateTime.parse(dateStr, formatter));
        System.out.println(LocalDateTime.parse(dateStr, formatter).atZone(ZoneId.systemDefault()));
        System.out.println(zonedDateTime);
        System.out.println(zonedDateTime.toLocalDateTime().atZone(ZoneId.systemDefault()));
    }

    /**
     * seems better
     *
     * @return
     * @throws Exception
     */
    public static String createXML() throws Exception {
        try (StringWriter stringWriter = new StringWriter()) {
            XMLOutputFactory xmlOutputFactory = XMLOutputFactory.newInstance();
            XMLStreamWriter xmlWriter = xmlOutputFactory.createXMLStreamWriter(stringWriter);
            xmlWriter.writeStartElement("transactions");
            xmlWriter.writeStartElement("transaction");
            xmlWriter.writeAttribute("TransactionHdrID", String.valueOf(23));
            xmlWriter.writeEndElement();
            xmlWriter.writeEndElement();
            xmlWriter.flush();
            xmlWriter.close();
            return stringWriter.toString();
        }
    }

    public static String generateXML() throws Exception {
        // Create a DocumentBuilderFactory and DocumentBuilder
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();

        // Create a new document
        Document document = builder.newDocument();

        // Create the root element
        Element rootElement = document.createElement("root");
        document.appendChild(rootElement);

        rootElement.setAttribute("name", "value");

        // Add child elements
        Element childElement = document.createElement("child");
        childElement.appendChild(document.createTextNode("Hello, World!"));
        rootElement.appendChild(childElement);

        // Convert the document to a string
        StringWriter writer = new StringWriter();
        javax.xml.transform.TransformerFactory.newInstance()
                .newTransformer()
                .transform(
                        new javax.xml.transform.dom.DOMSource(document),
                        new javax.xml.transform.stream.StreamResult(writer));

        return writer.toString();
    }

    private static String printCurrentMethodName() {
        return Thread.currentThread().getStackTrace()[1].getMethodName();
    }

    private static void nullCheck() {
        boolean isOriginalAmountNull = false;
        boolean isAmountNull = false;
        BigDecimal amount = new BigDecimal(1);
        BigDecimal originalAmount = new BigDecimal(2);
        boolean isAmountNotEqualToOriginalAmount =
                (!isAmountNull || !isOriginalAmountNull) && amount.compareTo(null) != 0;
        System.out.println(isAmountNotEqualToOriginalAmount);
    }

    private static void practice() {
        List<String> strings = List.of("a", "b", "c", "b", "a");
        Map<String, Long> groups =
                strings.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        var min = groups.entrySet().stream().max(Comparator.comparingLong(Map.Entry::getValue)).get();
        System.out.println(min);
    }

    private void updateTry() {
        Person person = new Person();
        person.setName("a");
        Person person2 = new Person();
        person2.setName("b");
        Person person3 = new Person();
        person3.setName("c");
        Imported imported = new Imported();
        List<Person> persons = new ArrayList<>();
        persons.add(person);
        persons.add(person2);
        persons.add(person3);
        imported.updateList(persons);
        System.out.println(persons);
    }

    private void updateList(List<Person> persons) {
        persons.forEach(person -> person.setName(person.getName() + "$$$"));
    }

    public static String frequencyToImpl(String input) {
        char[] charArray = input.toCharArray();
        List<Integer> integers = new ArrayList<>();

        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < input.length(); i = i + 2) {
            char ch = charArray[i];
            int freq = Character.getNumericValue(charArray[i + 1]);
            int freq2 = charArray[i + 1];
            for (int j = 0; j < freq; j++) {
                stringBuilder.append(ch);
            }
        }
        return stringBuilder.toString();
    }

    public static void streams() {
        List<List<String>> stringsList = List.of(List.of("1", "2", "193"), List.of("a", "b", "c", "d"));
        //        Long value = stringsList
        //                .stream()
        //                .mapToLong(Collection::size)
        //                .count();
        //        System.out.println("value: "+value);

        //        long flatMapCount = stringsList
        //                .stream()
        //                .flatMap(Collection::stream)
        //                        .toList()
        //                                .size();
        //        System.out.println("flatMapCount: "+flatMapCount);

        //        String maxValue = stringsList
        //                .stream()
        //                .flatMap(Collection::stream)
        //                .toList()
        //                .stream()
        //                .max(String::compareTo)
        //                .get();
        //        System.out.println("maxValue: "+maxValue);

        //         Map<String, Long> frequencies = stringsList.stream()
        //                .flatMap(Collection::stream)
        //                 .toList()
        //                 .stream()
        //                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        //        System.out.println("frequencies: "+frequencies);

        List<String> string =
                stringsList.stream().flatMap(Collection::stream).toList().stream()
                        .filter(str -> str.equals("e"))
                        .map(str -> str.toUpperCase())
                        .distinct()
                        .collect(Collectors.toList());
    }

    // for 13 items, 10 small and 3 large, return = 3 large!
    //  1 large = 5 & 1 small = 1
    public static long minimalNumberOfPackagesFristAttempt(
            long items, long availableLargePackages, long availableSmallPackages) {
        if (items == 0) return 0;

        long totalCap = availableLargePackages * 5 + availableSmallPackages;
        if (items < 0 || availableLargePackages <= 0 && availableSmallPackages <= 0 || totalCap < items)
            return -1;

        long largeRequirements = (long) Math.ceil(items / 5.0);
        long lowestLargeRequirements = (long) Math.floor(items / 5.0);
        long offsetReq = items % 5;

        if (largeRequirements <= availableLargePackages) {
            if (offsetReq == 1 && availableSmallPackages >= 1) return lowestLargeRequirements + 1;
            return largeRequirements;
        } else if (items <= availableSmallPackages) {
            return availableSmallPackages;
        } else {
            long smallRequirements = items - availableLargePackages * 5;
            return availableLargePackages + smallRequirements;
        }
    }
}
