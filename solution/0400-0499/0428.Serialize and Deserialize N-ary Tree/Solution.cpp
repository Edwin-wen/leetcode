// clang-format off
// ============================================================================
// 428. 序列化和反序列化 N 叉树 - 方法一：层序遍历 + 孩子结束哨兵
//
// 【算法思路】
// N 叉树每个节点的孩子数量不固定，直接输出层序值无法区分每个孩子归属于哪一个父节点。
// 序列化时先记录根节点值并入队；每当出队一个节点，将其所有孩子的值依次加入结果并入队，随后追加特殊分隔符「#」标记该节点的孩子列表到此结束，最终以逗号拼接。
// 反序列化时按逗号切分字符串，创建根节点入队；每当出队一个节点，连续读取后续元素构建子节点并入队，直到遇见「#」才切换到队列中的下一个父节点。
//
// 【图示推演】
// 以树 1 -> [3->[5, 6], 2, 4] 为例：
//   序列化: 写入根 「1」, 1入队
//     弹出 1: 写入孩子「3,2,4」并入队, 补结束符「#」
//     弹出 3: 写入孩子「5,6」并入队, 补结束符「#」
//     弹出 2, 4, 5, 6: 各无孩子 -> 分别写入「#」
//     结果串: 「1,3,2,4,#,5,6,#,#,#,#,#」
//
// 【复杂度分析】
// 时间复杂度：O(n)，序列化与反序列化各自访问每个节点及分隔符一次。
// 空间复杂度：O(n)，队列与序列化缓冲均需 O(n) 空间。
// ============================================================================
// clang-format on

/*
// Definition for a Node.
class Node {
public:
    int val;
    vector<Node*> children;

    Node() {}

    Node(int _val) {
        val = _val;
    }

    Node(int _val, vector<Node*> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Codec {
public:
    string serialize(Node* root) {
        if (!root) {
            return "";
        }
        queue<Node*> q{{root}};
        string ans = to_string(root->val);
        while (!q.empty()) {
            auto node = q.front();
            q.pop();
            // 序列化：出队当前节点，将其所有子节点值写入并入队
            for (auto child : node->children) {
                ans += "," + to_string(child->val);
                q.push(child);
            }
            // 用「#」标记当前节点孩子列表结束，便于反序列化界定父子归属
            ans += ",#";
        }
        return ans;
    }

    Node* deserialize(string data) {
        if (data.empty()) {
            return nullptr;
        }
        stringstream ss(data);
        string t;
        getline(ss, t, ',');
        Node* root = new Node(stoi(t), {});
        queue<Node*> q{{root}};
        while (!q.empty()) {
            auto node = q.front();
            q.pop();
            // 反序列化：不断读取直到「#」，把当前节点的所有孩子挂接并入队
            while (getline(ss, t, ',') && t != "#") {
                Node* child = new Node(stoi(t), {});
                node->children.push_back(child);
                q.push(child);
            }
        }
        return root;
    }
};

// Your Codec object will be instantiated and called as such:
// Codec codec;
// codec.deserialize(codec.serialize(root));
