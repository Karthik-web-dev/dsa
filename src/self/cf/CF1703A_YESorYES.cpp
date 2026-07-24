#include <bits/stdc++.h>
using namespace std;

using ll = long long;

void solve() {
  string s;
  cin >> s;
  bool cond = ((s[0] == 'Y' || s[0] == 'y') && (s[1] == 'e' || s[1] == 'E') &&
               (s[2] == 's' || s[2] == 'S'));
  cout << (cond ? "YES" : "NO") << endl;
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
