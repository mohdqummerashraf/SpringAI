import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class ArrayPractice {
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5};
        System.out.println("check array length:" + arr.length);
        int sum = 0;
        double avg;
        for(int num: arr){
            System.out.println("print the num:" + num);
            sum += num;
        }
        avg = sum / arr.length;
        System.out.println("avg of arr: " + avg);
        int[] arr1 = {1,2,3,4};
        int[] transformed = transformArr(arr1);
        System.out.println(java.util.Arrays.toString(transformed));
        int[] arrRandom = {20,12,32,12};
        int[] sortedArr = sortArr(arrRandom);
        System.out.println(Arrays.toString(sortedArr));

        int[] arrLarg = {10,11,32,29,21};
        int largestResult = largestNum(arrLarg);
        System.out.println("largest number in an array: " + largestResult);
        int secondlargestResult = secondLargest(arrLarg);
        System.out.println("second largest number in an array: " + secondlargestResult);

        int[] arrForReversing = {1,2,3,4,5};
        int[] reverseArrResult = reverseArr(arrForReversing);
        System.out.println(Arrays.toString(reverseArrResult));

        int[] zeroArr = {0, 1, 0, 3, 12};
        int[] zeroArrResult = moveZeroToEnd(zeroArr);
        System.out.println("Move zero to end: " + Arrays.toString(zeroArrResult));

        int[] duplicateArr = {1,1,2,2,2,3,3,3,4};
        int duplicateResult = removeDuplicates(duplicateArr);
        System.out.println(duplicateResult);

        int missingResult = findMissingNumber();
        System.out.println("missing result in array: " + missingResult);

        int duplicateNum = duplicateNum();
        System.out.print("duplicate number find: " + duplicateNum);

        freqArr();
        int repeatelement = firstRepeatElement();
        System.out.println("first repeat element: " + repeatelement);

        char firstRepeatCharResult = firstRepeatChar();
        System.out.println("first repeating character: " + firstRepeatCharResult);
    }

    public static int[] transformArr(int[] arr){
        int[] resultArr = new int[arr.length];
        for(int i=0; i<arr.length; i++){
             resultArr[i] = arr[i]*2;
        }
        return resultArr;
    }

    public static int[] sortArr(int[] arr){
//         int[] result = new int[arr.length];
         Arrays.sort(arr);
         return arr;
    }

//    Write a Java method that finds and returns the largest element in an integer array.
    public static int largestNum(int[] arr){
        int largestVal = arr[0];
        for(int num: arr){
            if(num>largestVal){
                largestVal = num;
            }
        }
        return largestVal;
    }
    public static int secondLargest(int[] arr){
        int firstMax = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        for(int num: arr){
            if(num > firstMax){
                secondMax = firstMax;
                firstMax = num;
            }else if(num < firstMax && num > secondMax){
                secondMax = num;
            }
        }
        return secondMax;
    }

//    Write a Java method that reverses an array without using another array.

    public static int[] reverseArr(int[] arr){
        int left = 0;
        int right = arr.length -1;
        while(right>left) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        return arr;
    }
//    Move All Zeros to the End
    public static int[] moveZeroToEnd(int[] arr) {
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[index] = arr[i];
                index++;
            }
        }
        while (index < arr.length) {
            arr[index] = 0;
            index++;
        }
        return arr;
    }

    public static int removeDuplicates(int[] arr){
        int left = 0;

        for(int i =1; i<arr.length; i++){
            if(arr[left] != arr[i]) {
                left++;
                arr[left] = arr[i];
            }
        }
        return left + 1;
    }

    public static int findMissingNumber() {
        int[] arr = {1, 2, 4, 5, 6};

        int sum = 0;
        int length = arr.length + 1;

        int expectedSum = length * (length + 1) / 2;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        return expectedSum - sum;
    }

    public static int duplicateNum(){
        int[] arr = {1, 3, 4, 2, 1};
         HashSet<Integer> set = new HashSet<>();
         for(int num: arr){
             if(set.contains(num)){
                 return num;
             }
             set.add(num);
         }
         return -1;
    }

    public static void freqArr(){
        int[] arr = {1, 2, 2, 3, 1, 1, 4};
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int num: arr) {
            if (map.containsKey(num)) {
                map.put(num, map.get(num) + 1);
            }
            map.put(num, 1);
        }
        map.forEach((key, value)->
                System.out.println(key + " -> " + value)
        );
    }

    public static int firstRepeatElement(){
        int[] arr = {4, 5, 1, 2, 1, 4, 5};
        HashMap<Integer,Integer> map = new HashMap<>();
        int result = -1;
        for(int num: arr){
            if(map.containsKey(num)){
                map.put(num, map.get(num) + 1);
            }else {
                map.put(num, 1);
            }
        }
        for(int num: arr){
            if(map.get(num) == 1){
                result = num;
                break;
            }
        }
        return result;

    }

    public static char firstRepeatChar() {
        String str = "programming";
        HashMap<Character, Integer> map= new HashMap<>();
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(map.containsKey(ch)){
                map.put(ch, map.get(ch) + 1);
            }else{
                map.put(ch, 1);
            }
        }
        for(int i=0; i<str.length(); i++) {
            char ch = str.charAt(i);
            if (map.get(ch) > 1) {
                return ch;

            }
        }
        return '\0';
    }

//    Check Whether Two Strings Are Anagrams

    public static boolean checkAnagram(){
        String str1 = "listen";
        String str2 = "silent";
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0; i<str1.length(); i++){
            char character = str1.charAt(i);
            if(map.containsKey(character)){
                map.put(character, map.get(character) + 1);
            }else{
                map.put(character, 1);
            }
        }
        for(int i = 0; i < str2.length(); i++){
            char character = str1.charAt(i);
            if(!map.containsKey(character)){
                return false;
            }
            map.put(character, map.get(character) - 1);

            if (map.get(character) < 0) {
                return false;
            }
        }
        return true;
    }
    public static int[] twoSum(){
        int[] arr = {2,7,10,13,15};
        int target = 9;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            int complement = target - num;
            if(map.containsKey(complement)){
                return new int[] {num, complement};
            }
            map.put(num, i);
        }
        return new int[]{-1, -1};
    }
}


