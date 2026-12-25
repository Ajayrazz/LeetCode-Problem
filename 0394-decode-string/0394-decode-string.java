class Solution {
    public String decodeString(String s) {
        Stack<Integer> countStack = new Stack<>();
        Stack<StringBuilder> stringStack = new Stack<>();
        StringBuilder currentString = new StringBuilder();
        int k = 0;

        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                k = k * 10 + (ch - '0');
            }
            else if(ch == '['){
                countStack.push(k);
                stringStack.push(currentString);
                currentString = new StringBuilder();
                k = 0;
            }
            else if(ch == ']'){
                int repeat = countStack.pop();
                StringBuilder decodeString = stringStack.pop();

                while(repeat-- > 0){
                    decodeString.append(currentString);
                }

                currentString = decodeString;
            }
            else {
                currentString.append(ch);
            }
        }

        return currentString.toString();
    }
}