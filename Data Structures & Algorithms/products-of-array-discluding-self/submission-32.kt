class Solution {
    fun productExceptSelf(nums: IntArray): IntArray {
        var res = IntArray(nums.size)

        var left = 1
        res[0] = 1
        for(i in 1 until nums.size){
            left = nums[i-1] * left
            res[i] = left
            
        }

        var right = nums[nums.size-1]
        for(i in nums.size - 2 downTo 0){
            res[i] = res[i]*right
            right = right * nums[i]
        }
        return res

    }
}
