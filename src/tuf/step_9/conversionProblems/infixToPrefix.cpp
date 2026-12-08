#include <iostream>
#include <stack>
using namespace std;

int priority(char c) {
  switch (c) {
  case '^':
    return 3;
  case '/':
  case '*':
    return 2;
  case '+':
  case '-':
    return 1;
  default:
    return -1;
  }
}

string reverse() { return ""; }

string infixToPostfix(string s) {
  s = reverse(s);
  int i = 0;
  string ans = "";
  int n = s.length();
  stack<char> st;

  while (i <= n) {
    if ((s[i] >= 'A' && s[i] <= 'Z') || (s[i] >= 'a' && s[i] <= 'z') ||
        (s[i] >= '0' && s[i] <= '9')) {
      ans += s[i];
    } else if (s[i] == '(') {
      st.push(s[i]);
    } else if (s[i] == ')') {
      while (!st.empty() && st.top() != '(') {
        ans += st.top();
        st.pop();
      }
      st.pop();
    } else {
      if (s[i] == '^') {
        while (!st.empty() && priority(s[i]) <= priority(st.top())) {
          ans += st.top();
          st.pop();
        }
      } else {
        while (!st.empty() && priority(s[i]) < priority(st.top())) {
          ans += st.top();
          st.pop();
        }
      }
      st.push(s[i]);
    }
    i++;
  }

  while (!st.empty()) {
    ans += st.top();
    st.pop();
  }

  ans = reverse(ans);

  return ans;
}

int main() { return 0; }

/*
 * 1. Reverse the infix
 * 2. Infix to postfix
 * 3. reverse that ans
 *
 * */
