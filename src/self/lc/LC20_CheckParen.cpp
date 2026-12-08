class Solution {
public:
  bool isValid(string s) {
    int n = s.length();
    stack<char> st;
    for (char c : s) {
      if (c == '(' || c == '{' || c == '[')
        st.push(c);
      else {
        if (st.empty())
          return false;
        char ch = st.top();
        st.pop();
        if ((c == ')' && ch == '(') || (c == '}' && ch == '{') ||
            (c == ']' && ch == '[')) {
        } else {
          return false;
        }
      }
    }
    return st.empty();
  }
};
