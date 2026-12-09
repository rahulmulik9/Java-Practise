package December26.Day9;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TowSum {

    public static int[] isPresent(int[] nums, int target) {
      Map<Integer,Integer> visited  = new HashMap<>();
      for(int a : nums){
          if(visited.containsKey(target-a)){
              return new int[]{a,target-a};
          }
          visited.put(a,a);
      }
      return  new int[0];
    }

    public static void main(String[] args) {
        int nums[] = {1,5,8,6,7,2,5};

        int [] pairNums = isPresent(nums,14);

        Arrays.stream(pairNums).forEach(System.out::println);

    }

}
