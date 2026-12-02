// clang-format off
// ============================================================================
// 1825. 求出 MK 平均值 - 方法一：三有序集合 + 队列
//
// 【算法思路】
// 维护一个长度不超过 m 的队列 q 记录窗口内元素顺序，以及三个有序集合 lo、mid、hi：
// lo 维护最小的 k 个元素，hi 维护最大的 k 个元素，mid 维护中间 m - 2k 个元素并用 s 实时记录 mid 的元素和。
// 每次 addElement 先按值插入对应集合并入队；若队列长度超过 m 则弹出队首并从所属集合删除；
// 最后通过四组 while 循环在 lo/hi 与 mid 之间搬移极值元素，使 lo 与 hi 大小重新恢复为 k。查询直接返回 s / (m - 2k)。
//
// 【图示推演】
// 示例: m = 3, k = 1
//   加入 3, 1, 10 -> 平衡后 lo={1}, mid={3}(s=3), hi={10} -> MKAverage = 3
//   加入 5, 弹出 3 -> 平衡后 lo={1}, mid={5}(s=5), hi={10} -> MKAverage = 5。
//
// 【复杂度分析】
// 时间复杂度：addElement 为 O(log m)，calculateMKAverage 为 O(1)。
// 空间复杂度：O(m)，队列与三个有序集合共存储 m 个元素。
// ============================================================================
// clang-format on

class MKAverage {
public:
    MKAverage(int m, int k) {
        this->m = m;
        this->k = k;
    }

    void addElement(int num) {
        // 按值域将新元素插入 lo、hi 或 mid（同时维护 mid 和 s）
        if (lo.empty() || num <= *lo.rbegin()) {
            lo.insert(num);
        } else if (hi.empty() || num >= *hi.begin()) {
            hi.insert(num);
        } else {
            mid.insert(num);
            s += num;
        }

        q.push(num);
        // 窗口超长时弹出队首元素并从对应集合中移除
        if (q.size() > m) {
            int x = q.front();
            q.pop();
            if (lo.find(x) != lo.end()) {
                lo.erase(lo.find(x));
            } else if (hi.find(x) != hi.end()) {
                hi.erase(hi.find(x));
            } else {
                mid.erase(mid.find(x));
                s -= x;
            }
        }
        // 将 lo、hi 与 mid 之间溢出或不足的边界元素搬移以恢复平衡
        while (lo.size() > k) {
            int x = *lo.rbegin();
            lo.erase(prev(lo.end()));
            mid.insert(x);
            s += x;
        }
        while (hi.size() > k) {
            int x = *hi.begin();
            hi.erase(hi.begin());
            mid.insert(x);
            s += x;
        }
        while (lo.size() < k && mid.size()) {
            int x = *mid.begin();
            mid.erase(mid.begin());
            s -= x;
            lo.insert(x);
        }
        while (hi.size() < k && mid.size()) {
            int x = *mid.rbegin();
            mid.erase(prev(mid.end()));
            s -= x;
            hi.insert(x);
        }
    }

    int calculateMKAverage() {
        return q.size() < m ? -1 : s / (q.size() - k * 2);
    }

private:
    int m, k;
    long long s = 0;
    queue<int> q;
    multiset<int> lo, mid, hi;
};

/**
 * Your MKAverage object will be instantiated and called as such:
 * MKAverage* obj = new MKAverage(m, k);
 * obj->addElement(num);
 * int param_2 = obj->calculateMKAverage();
 */