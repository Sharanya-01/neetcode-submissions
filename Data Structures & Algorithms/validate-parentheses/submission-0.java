class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        HashMap<Character, Character> closeToOpenMap = new HashMap<>();
        closeToOpenMap.put(']','[');
        closeToOpenMap.put(')','(');
        closeToOpenMap.put('}','{');

        for(char c: s.toCharArray()) {
            if(!stack.isEmpty() && closeToOpenMap.containsKey(c) && closeToOpenMap.get(c) == stack.peek())
                stack.pop();
            else
                stack.push(c);
        }
        return stack.isEmpty();
    }
} 