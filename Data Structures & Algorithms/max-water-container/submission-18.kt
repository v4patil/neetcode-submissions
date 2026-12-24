class Solution {
    fun maxArea(heights: IntArray): Int {
        var maxArea = Integer.MIN_VALUE
        var left = 0
        var right = heights.size-1

        while(left < right){
            val height = minOf(heights[left], heights[right])
            val width = right - left
            maxArea = maxOf(maxArea, height*width)
            if(heights[left] < heights[right]){
                    left++
            }else{
                right--
            }
        }
        return maxArea

    }
}
