class Solution {
    public boolean isValid(String s) {
        Map<Character, Character> map = Map.of(
            ')', '(',
            ']', '[',
            '}', '{'
        );
        Deque<Character> stack = new ArrayDeque();

        for(int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if(!map.containsKey(c)) {
                stack.push(c);
            } else {
                if(stack.isEmpty() || !stack.pop().equals(map.get(c))) {
                    return false;
                }
            }

        }
        return stack.isEmpty();
    }
}
