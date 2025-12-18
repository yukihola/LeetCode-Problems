import java.util.*;

public class Solution {
    public List<String> letterCombinations(String digits) {
        // Input: digits = "23"
        //Output: ["ad","ae","af","bd","be","bf","cd","ce","cf"]
        //Input: digits = "2"
        //Output: ["a","b","c"]
        List<String> result = new ArrayList<>();

        if (digits == null || digits.isEmpty()) {
            return new ArrayList<>();
        }

        Map<Character, String> map = new HashMap<>();
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");

        result.add("");

        for (char digit : digits.toCharArray()) {
            String letters = map.get(digit);
            List<String> temp = new ArrayList<>();

            for (String combination : result) {
                for (char letter : letters.toCharArray()) {
                    temp.add(combination + letter);
                }
            }

            result = temp;
        }

        return result;
    }

    public int threeSumClosest(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        int closest = nums[0] + nums[1] + nums[2];

        // [-1,2,1,-4] => [-4,-1,1,2]
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                int diff = Math.abs(target - sum);

                if (Math.abs(target - sum) < Math.abs(target - closest)) {
                    closest = sum;
                    map.put(diff, sum);
                }

                if (sum < target) {
                    left++;
                } else if (sum > target) {
                    right--;
                } else {
                    return sum;
                }
            }
        }

        return closest;
    }

    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    while (left < right && nums[left] == nums[left + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;

                    left++;
                    right--;
                }
                else if (sum < 0) {
                    left++;
                }
                else {
                    right--;
                }
            }
        }

        return result;
    }

    public int maxArea(int[] height) {
        //Input: height = [1,8,6,2,5,4,8,3,7]
        //Output: 49
        //Explanation: The above vertical lines are represented by array [1,8,6,2,5,4,8,3,7].
        // In this case, the max area of water (blue section) the container can contain is 49.

        int maxArea = 0;

        for (int i = 0; i < height.length - 1; i++) {
            for (int j = i + 1; j < height.length; j++) {
                int width = j - i;
                int area = Math.min(height[i], height[j]) * width;
                if (area > maxArea) {
                    maxArea = area;
                }
            }
        }

        return maxArea;
    }

    public int maxArea2(int[] height) {
        int left = 0, right = height.length - 1;
        int maxArea = 0;

        while (left < right) {
            int width = right - left;
            int area = Math.min(height[left], height[right]) * width;
            maxArea = Math.max(maxArea, area);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxArea;
    }

    public static int returnAdjCharsIdx(String s) {
        if (s.length() < 2) {
            return -1;
        }

        int index = 0;
        while (index < s.length() - 1) {
            if (s. charAt(index) == s.charAt(index + 1)) {
                return index;
            } else {
                index ++;
            }
        }

        return -1;
    }
}
