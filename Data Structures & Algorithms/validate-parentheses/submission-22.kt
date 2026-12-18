class Solution {
    fun isValid(s: String) : Boolean {
        if(s.length % 2 != 0){
            return false
        }
        var stack = kotlin.collections.ArrayDeque<Char>()

        s.forEach{
            if(it == '(' ||
            it == '['||
            it == '{'
            ){
                stack.addLast(it)
            }else{
                val topC = stack.removeLastOrNull() ?: return false
                                
                if((topC == '(' && it == ')') ||
                    (topC == '[' && it == ']') ||
                    (topC == '{' && it == '}')
                ){
                    
                }else{
return false
                }
                
            }
        }
        return stack.isEmpty()
    }
}
