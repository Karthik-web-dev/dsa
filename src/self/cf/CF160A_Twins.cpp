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
  int coins[n];
  int arrsum = 0;
  for (int i = 0; i < n; i++) {
    int k;
    cin >> k;
    coins[i] = k;
    arrsum += k;
  }

  sort(coins, coins + n);

  int mySum = 0;
  int myCoins = 0;

  for (int i = n - 1; i >= 0; i--) {
    mySum += coins[i];
    arrsum -= coins[i];
    myCoins++;

    if (mySum > arrsum)
      break;
  }

  cout << myCoins;
}

int32_t main() {
  ios::sync_with_stdio(false);
  cin.tie(nullptr);
#ifndef ONLINE_JUDGE
  freopen("input.txt", "r", stdin);
  freopen("output.txt", "w", stdout);
#endif

  solve();
  return 0;
}
