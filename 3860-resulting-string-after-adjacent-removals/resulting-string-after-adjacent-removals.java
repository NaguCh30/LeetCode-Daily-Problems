class Solution {
    public String resultingString(String s) {
        
        Stack<Character> stack = new Stack<>();
        
        for (char ch : s.toCharArray()) {
            
            if (!stack.isEmpty()) {
                
                char top = stack.peek();
                
                if (Math.abs(ch - top) == 1 ||
                    Math.abs(ch - top) == 25) {
                    
                    stack.pop();
                    continue;
                }
            }
            
            stack.push(ch);
        }
        
        StringBuilder result = new StringBuilder();
        
        for (char ch : stack) {
            result.append(ch);
        }
        
        return result.toString();
    }
}
