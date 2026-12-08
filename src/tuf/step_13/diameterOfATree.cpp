#include <bits/stdc++.h>
using namespace std;

struct Node {
public:
  int val;
  Node *left;
  Node *right;
  Node(int data) {
    val = data;
    left = nullptr;
    right = nullptr;
  }
  Node(int data, Node *l, Node *r) {
    val = data;
    left = l;
    right = r;
  }
};

Node *buildTree(vector<int> nodes) {
  if (nodes.empty() || nodes[0] == -1)
    return nullptr;

  Node *root = new Node(nodes[0]);
  queue<Node *> q;
  q.push(root);

  size_t i = 1;

  while (!q.empty() && i < nodes.size()) {
    Node *curr = q.front();
    q.pop();

    if (nodes[i] != -1) {
      curr->left = new Node(nodes[i]);
      q.push(curr->left);
    }
    i++;

    if (i < nodes.size() && nodes[i] != -1) {
      curr->right = new Node(nodes[i]);
      q.push(curr->right);
    }
    i++;
  }

  return root;
}

int height(Node *root) {
  if (root == NULL)
    return 0;
  int lh = height(root->left);
  int rh = height(root->right);
  return 1 + max(lh, rh);
}

int diametre_brute(Node *root) {
  if (root == NULL)
    return 0;

  int lh = height(root->left);
  int rh = height(root->right);

  int curr = lh + rh;

  int ld = diametre_brute(root->left);
  int rd = diametre_brute(root->right);

  return max(curr, max(ld, rd));
}

int diametre_optimal(Node *root, int &maxi) {
  if (root == NULL)
    return 0;
  int lh = diametre_optimal(root->left, maxi);
  int rh = diametre_optimal(root->right, maxi);
  maxi = max(maxi, lh + rh);
  return 1 + max(lh, rh);
}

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
  Node *root = buildTree(input_data);
  cout << diametre_brute(root) << '\n';
  int diameter = 0;
  diametre_optimal(root, diameter);
  cout << diameter;
  return 0;
}
