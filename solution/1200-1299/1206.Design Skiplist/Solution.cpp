// clang-format off
// ============================================================================
// 1206. 设计跳表 - 方法一：多层索引链表（概率跳表）
// 【算法思路】
// 1. 维护带虚拟头节点 head 的多层有序链表，每层作为下层的稀疏索引；findClosest 在当前层向右滑动至最后一个严格小于 target 的前驱节点。
// 2. search/add/erase 均从最高层 level - 1 逐层向下定位前驱：add 以概率 p 随机生成新节点层高 lv 并逐层插入；erase 在每层断开首个值等于 num 的节点并在末尾收缩空高层。
// 【图示推演】
// L2: head ----------------> 50 --------> null
// L1: head -------> 30 ----> 50 ---> 70 -> null
// L0: head -> 10 -> 30 -> 40 -> 50 -> 70 -> null
// search(40): L2停head -> L1停30 -> L0停30，查 next=40 命中!
// 【复杂度分析】
// 时间复杂度：search/add/erase 期望均为 O(log n)；空间复杂度：期望 O(n)。
// ============================================================================
// clang-format on

struct Node {
    int val;
    vector<Node*> next;
    Node(int v, int level)
        : val(v)
        , next(level, nullptr) {}
};

class Skiplist {
public:
    const int p = RAND_MAX / 4;
    const int maxLevel = 32;
    Node* head;
    int level;

    Skiplist() {
        head = new Node(-1, maxLevel);
        level = 0;
    }

    bool search(int target) {
        Node* curr = head;
        for (int i = level - 1; ~i; --i) {
            // 在当前层向右找到最后一个小于 target 的前驱节点
            curr = findClosest(curr, i, target);
            if (curr->next[i] && curr->next[i]->val == target) return true;
        }
        return false;
    }

    void add(int num) {
        Node* curr = head;
        int lv = randomLevel();
        Node* node = new Node(num, lv);
        level = max(level, lv);
        for (int i = level - 1; ~i; --i) {
            curr = findClosest(curr, i, num);
            // 若当前层低于新节点随机层高 lv，则在该层插入新节点
            if (i < lv) {
                node->next[i] = curr->next[i];
                curr->next[i] = node;
            }
        }
    }

    bool erase(int num) {
        Node* curr = head;
        bool ok = false;
        for (int i = level - 1; ~i; --i) {
            curr = findClosest(curr, i, num);
            if (curr->next[i] && curr->next[i]->val == num) {
                curr->next[i] = curr->next[i]->next[i];
                ok = true;
            }
        }
        // 删除后若最高层已无节点，收缩跳表当前最大层数
        while (level > 1 && !head->next[level - 1]) --level;
        return ok;
    }

    Node* findClosest(Node* curr, int level, int target) {
        while (curr->next[level] && curr->next[level]->val < target) curr = curr->next[level];
        return curr;
    }

    int randomLevel() {
        int lv = 1;
        while (lv < maxLevel && rand() < p) ++lv;
        return lv;
    }
};

/**
 * Your Skiplist object will be instantiated and called as such:
 * Skiplist* obj = new Skiplist();
 * bool param_1 = obj->search(target);
 * obj->add(num);
 * bool param_3 = obj->erase(num);
 */