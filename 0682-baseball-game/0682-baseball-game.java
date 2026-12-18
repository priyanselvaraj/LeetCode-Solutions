class Solution {
    public int calPoints(String[] s) {
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < s.length; i++) {
            if (s[i].equals("C")) {
                st.pop();
            } else if (s[i].equals("D")) {
                st.push(st.peek() * 2);
            } else if (s[i].equals("+")) {
                int b = st.pop();
                int a = st.peek();
                int r = a + b;
                st.push(b);
                st.push(r);
            } else {
                st.push(Integer.parseInt(s[i]));
            }
        }
        int res = 0;
        for (int ch : st) {
            res += ch;
        }
        return res;
    }
}