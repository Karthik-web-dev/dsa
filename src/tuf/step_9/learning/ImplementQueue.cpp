#include <bits/stdc++.h>
using namespace std;

class QueueUArray {
private:
  static int capacity;
  vector<int> q;
  int curSize = 0;
  int start = -1;
  int end = -1;

public:
  void push(int x) {
    if (curSize >= 4)
      return;
    if (curSize == 0) {
      start = 0;
      end = 0;
    } else
      end = (end + 1) % capacity;
    q[end] = x;
    curSize++;
  }

  int top() {
    if (start == -1)
      return -1;
    return q[start];
  }

  int pop() {
    int element;
    if (curSize == 0)
      return INT_MIN;
    element = q[start];
    if (curSize == 1)
      start = end = -1;
    else {
      start = (start + 1) % capacity;
    }
    curSize -= 1;
    return element;
  }

  int size() { return curSize; }
};

int QueueUArray::capacity = 4;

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
