class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        val result = hashMapOf<String, MutableList<String>>()
        for (str in strs) {
            val key = str.toCharArray().sorted().joinToString("")
            result.getOrPut(key){ArrayList()}.add(str)
        }
        return result.values.toList()

    }
}
