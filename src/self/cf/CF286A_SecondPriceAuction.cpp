#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using ld = long double;
using pii = pair<int, int>;
using pll = pair<ll, ll>;
using vi = vector<int>;
using vll = vector<ll>;

#define all(x) (x).begin(), (x).end()
#define rall(x) (x).rbegin(), (x).rend()
#define sz(x) (int)(x).size()

const int INF = 1e9;
const ll LLINF = 1e18;
const int MOD = 1e9 + 7;

#ifdef LOCAL
#define dbg(x) cerr << #x << " = " << (x) << endl
#else
#define dbg(x)
#endif

void solve() {
  int n;
  cin >> n;

  vi bidders;
  int value;
  for (int i = 0; i < n; i++) {
    cin >> value;
    bidders.push_back(value);
  }

  int largest = INT_MIN;
  int secondLast = INT_MIN;
  int secondLargestIdx = -1;
  int largestIdx = -1;

  for (int i = 0; i < n; i++) {
    if (bidders[i] > largest) {
      secondLast = largest;
      secondLargestIdx = largestIdx;
      largest = bidders[i];
      largestIdx = i;
    } else if (bidders[i] > secondLast && bidders[i] != largest) {
      secondLast = bidders[i];
      secondLargestIdx = i;
    }
  }
  cout << largestIdx + 1 << " " << secondLast << endl;
}

int32_t main() {
  ios::sync_with_stdio(false);
  cin.tie(nullptr);
#ifndef ONLINE_JUDGE
  freopen("input.txt", "r", stdin);
  freopen("output.txt", "w", stdout);
#endif

  int t = 1;
  cin >> t;
  while (t--) {
    solve();
  }
  return 0;
}
