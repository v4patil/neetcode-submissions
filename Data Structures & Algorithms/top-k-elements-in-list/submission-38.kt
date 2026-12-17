class Solution {
    fun topKFrequent(nums: IntArray, k: Int): IntArray {
        var map = hashMapOf<Int, Int>()//value, count

        for(num in nums){
            if(map.contains(num)){
                var currentCount = map.getOrDefault(num,0)+1
                map[num] = currentCount
            }else{
                map[num] = 1
            }
        }

        var arr = Array(nums.size+1) { mutableListOf<Int>() }
        map.forEach{(value, count) ->
            arr[count].add(value)
        }

        var res = IntArray(k)
        var count = 0
        for(i in arr.lastIndex downTo 0){
            val list = arr[i]
            list.forEach{
                if(count < k){
                res[count++] = it
    
                }else{
                    return res
                }
            }
        }
        return res
        
    }
}
