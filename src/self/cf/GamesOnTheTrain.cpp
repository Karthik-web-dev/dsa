#include <bits/stdc++.h>
using namespace std;

using ll = long long;

void solve() {
  int towers;
  cin >> towers;

  int min_height = INT_MAX;
  int max_height = INT_MIN;
  for (int i = 0; i < towers; i++) {
    int tower;
    cin >> tower;
    if (tower < min_height) {
      min_height = tower;
    }

    if (tower > max_height) {
      max_height = tower;
    }
  }

  cout << (max_height + 1) - min_height;
}

int main() {
  ios::sync_with_stdio(false);
  cin.tie(nullptr);

#ifndef ONLINE_JUDGE
  freopen("input.txt", "r", stdin);
  freopen("output.txt", "w", stdout);
#endif

  int t;
  cin >> t;
  while (t--) {
    solve();
  }

  return 0;
}
