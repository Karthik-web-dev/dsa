#include <bits/stdc++.h>
using namespace std;

class stackUarray {
private:
  int st[10];
  int top = -1;

public:
  void push(int value) {
    if (top >= 10)
      return;
    top = top + 1;
    st[top] = value;
  }

  void pop() {
    if (top == -1)
      return;
    top = top - 1;
  }

  int size() { return top + 1; }
  int gettop() { return st[top]; }
};

int main() {
  ios::sync_with_stdio(false);
  cin.tie(nullptr);

  ifstream input("input.txt");
  ofstream output("output.txt");

  if (input.is_open()) {
    cin.rdbuf(input.rdbuf());
    cout.rdbuf(output.rdbuf());
  }

  int n;
  if (!(cin >> n))
    return 0;

  vector<int> input_data;

  for (int y = 0; y < n; y++) {
    if (cin) {
      int x;
      cin >> x;
      input_data.push_back(x);
    }
  }

  for (int z = 0; z < input_data.size(); z++) {
    cout << input_data[z] << '\n';
  }

  return 0;
}
