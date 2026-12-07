// clang-format off
// ============================================================================
// 2241. 设计一个 ATM 机器 - 方法一：贪心模拟
// 【题目描述】
// 一个 ATM 机器，存有 5 种面值的钞票：20 ，50 ，100 ，200 和 500 美元。初始时，ATM 机是空的。用户可以用它存或者取任意数目的钱。
//
// 取款时，机器会优先取 较大 数额的钱。
//
// - 比方说，你想取 $300 ，并且机器里有 2 张 $50 的钞票，1 张 $100 的钞票和1 张 $200 的钞票，那么机器会取出 $100 和 $200 的钞票。
//
// - 但是，如果你想取 $600 ，机器里有 3 张 $200 的钞票和1 张 $500 的钞票，那么取款请求会被拒绝，因为机器会先取出 $500 的钞票，然后无法取出剩余的 $100 。注意，因为有 $500 钞票的存在，机器 不能 取 $200 的钞票。
//
// 请你实现 ATM 类：
//
// - ATM() 初始化 ATM 对象。
//
// - void deposit(int[] banknotesCount) 分别存入 $20 ，$50，$100，$200 和 $500 钞票的数目。
//
// - int[] withdraw(int amount) 返回一个长度为 5 的数组，分别表示 $20 ，$50，$100 ，$200 和 $500 钞票的数目，并且更新 ATM 机里取款后钞票的剩余数量。如果无法取出指定数额的钱，请返回 [-1] （这种情况下 不 取出任何钞票）。
//
// 示例 1：
//
// 输入：
// ["ATM", "deposit", "withdraw", "deposit", "withdraw", "withdraw"]
// [[], [[0,0,1,2,1]], [600], [[0,1,0,1,1]], [600], [550]]
// 输出：
// [null, null, [0,0,1,0,1], null, [-1], [0,1,0,0,1]]
//
// 解释：
// ATM atm = new ATM();
// atm.deposit([0,0,1,2,1]); // 存入 1 张 $100 ，2 张 $200 和 1 张 $500 的钞票。
// atm.withdraw(600); // 返回 [0,0,1,0,1] 。机器返回 1 张 $100 和 1 张 $500 的钞票。机器里剩余钞票的数量为 [0,0,0,2,0] 。
// atm.deposit([0,1,0,1,1]); // 存入 1 张 $50 ，1 张 $200 和 1 张 $500 的钞票。
//  // 机器中剩余钞票数量为 [0,1,0,3,1] 。
// atm.withdraw(600); // 返回 [-1] 。机器会尝试取出 $500 的钞票，然后无法得到剩余的 $100 ，所以取款请求会被拒绝。
//  // 由于请求被拒绝，机器中钞票的数量不会发生改变。
// atm.withdraw(550); // 返回 [0,1,0,0,1] ，机器会返回 1 张 $50 的钞票和 1 张 $500 的钞票。
//
// 提示：
//
// - banknotesCount.length == 5
//
// - 0 <= banknotesCount[i] <= 10^9
//
// - 1 <= amount <= 10^9
//
// - 总共 最多有 5000 次 withdraw 和 deposit 的调用。
//
// - 函数 withdraw 和 deposit 至少各有 一次 调用。
//
// 【算法思路】
// ATM 机共有 5 种固定面额 d = [20, 50, 100, 200, 500]，用数组 cnt 维护每种面额当前的库存张数。
// 存款 deposit 直接将对应面额的张数累加到 cnt 中。
// 取款 withdraw 严格按照题目要求从大面额到小面额贪心尝试：对第 i 种面额最多取 min(floor(amount / d[i]), cnt[i]) 张并扣减 amount；若全部尝试完后 amount > 0，说明无法凑齐，直接返回 [-1] 且不修改库存，否则才真正从 cnt 中扣除。
// 【图示推演】
// 设库存 cnt = [0, 0, 1, 2, 1] (100x1, 200x2, 500x1)，执行 withdraw(600)：
//   面额 500: min(600/500, 1) = 1 张 -> 余 100
//   面额 200: min(100/200, 2) = 0 张 -> 余 100
//   面额 100: min(100/100, 1) = 1 张 -> 余 0
// amount == 0，扣减库存为 [0, 0, 0, 2, 0]，返回 [0, 0, 1, 0, 1]。
// 【复杂度分析】
// 时间复杂度：deposit 和 withdraw 均为 O(1)，面额种类数固定为 5。
// 空间复杂度：O(1)，仅维护长度为 5 的库存数组。
// ============================================================================
// clang-format on

class ATM {
public:
    ATM() {
    }

    void deposit(vector<int> banknotesCount) {
        for (int i = 0; i < banknotesCount.size(); ++i) {
            // 存款：按面额累加各钞票库存数量
            cnt[i] += banknotesCount[i];
        }
    }

    vector<int> withdraw(int amount) {
        vector<int> ans(m);
        for (int i = m - 1; ~i; --i) {
            // 从大到小贪心计算每种面额最多可取出的张数
            ans[i] = min(1ll * amount / d[i], cnt[i]);
            amount -= ans[i] * d[i];
        }
        // 若仍有剩余金额未凑齐，则本次取款失败且不修改库存
        if (amount > 0) {
            return {-1};
        }
        for (int i = 0; i < m; ++i) {
            // 确认可全额取出后，正式从库存中扣除对应张数
            cnt[i] -= ans[i];
        }
        return ans;
    }

private:
    static constexpr int d[5] = {20, 50, 100, 200, 500};
    static constexpr int m = size(d);
    long long cnt[m] = {0};
};

/**
 * Your ATM object will be instantiated and called as such:
 * ATM* obj = new ATM();
 * obj->deposit(banknotesCount);
 * vector<int> param_2 = obj->withdraw(amount);
 */
