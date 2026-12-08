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

int heightOfTree_iterative(Node *root) {
  if (root == NULL)
    return 0;
  queue<Node *> q;
  q.push(root);
  int level = 0;
  while (!q.empty()) {
    int s = q.size();
    for (int i = 0; i < s; i++) {
      Node *node = q.front();
      q.pop();
      if (node->left != NULL)
        q.push(node->left);
      if (node->right != NULL)
        q.push(node->right);
    }
    level++;
  }
  return level;
}

int heightOfTree_recursive(Node *root) {
  if (root == NULL)
    return 0;
  int lh = heightOfTree_recursive(root->left);
  int rh = heightOfTree_recursive(root->right);
  return (1 + max(lh, rh));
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
  vector<int> out;
  int leveli = heightOfTree_iterative(root);
  int recuri = heightOfTree_recursive(root);

  cout << leveli << " " << recuri;

  return 0;
}
