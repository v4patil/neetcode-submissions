class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        if(nums == null){
            return intArrayOf(-1,-1)
        }
        var map = hashMapOf<Int, Int>()// value, position

        for(i in nums.indices){
            val expectedValue = target - nums[i]
            if(map.contains(expectedValue)){
                val pos1 = map.getOrDefault(expectedValue, 0)
                return intArrayOf(pos1, i)
            }
            map[nums[i]] = i
        }
        return intArrayOf()
    }
}
