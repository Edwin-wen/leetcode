// ============================================================================
// 2043. 简易银行系统 - 方法一：模拟
// 【算法思路】
// 使用数组 balance 存储 n 个账户的余额，账户编号 account 从 1 开始，对应数组下标 account - 1。
// 每次转账、存款或取款操作前先校验账户编号是否落在 [1, n] 范围内（题目保证传入正整数，故只需判断 <= n），转账与取款还需校验余额不少于交易金额，合法则 O(1) 原地更新余额。
// 【图示推演】
// 初始 balance = [10, 100, 20, 50, 30]（对应账户 1~5）：
//   withdraw(3, 10)：账户 3 余额 20 >= 10 -> 扣款后 balance[2] = 10，返回 true
//   transfer(5, 1, 20)：账户 5 余额 30 >= 20 -> balance[4]=10, balance[0]=30，返回 true
//   deposit(5, 20)：账户 5 合法 -> balance[4] = 30，返回 true
//   withdraw(10, 50)：账户 10 > 5 非法 -> 返回 false
// 【复杂度分析】
// 时间复杂度：初始化 O(1)（或拷贝数组 O(n)），单次 transfer / deposit / withdraw 均为 O(1)。
// 空间复杂度：O(1)（不计存储余额数组本身）。
// ============================================================================

struct Bank {
    balance: Vec<i64>,
}

/**
 * `&self` means the method takes an immutable reference.
 * If you need a mutable reference, change it to `&mut self` instead.
 */
impl Bank {
    fn new(balance: Vec<i64>) -> Self {
        Bank { balance }
    }

    fn transfer(&mut self, account1: i32, account2: i32, money: i64) -> bool {
        let (account1, account2, n) = (account1 as usize, account2 as usize, self.balance.len());
        // 校验转出与转入账户编号是否超出总账户数 n
        if n < account1 || n < account2 {
            return false;
        }
        // 校验转出账户余额是否足够支付 money
        if self.balance[account1 - 1] < money {
            return false;
        }
        self.balance[account1 - 1] -= money;
        self.balance[account2 - 1] += money;
        true
    }

    fn deposit(&mut self, account: i32, money: i64) -> bool {
        let (account, n) = (account as usize, self.balance.len());
        // 校验存款账户编号合法性
        if n < account {
            return false;
        }
        self.balance[account - 1] += money;
        true
    }

    fn withdraw(&mut self, account: i32, money: i64) -> bool {
        let (account, n) = (account as usize, self.balance.len());
        if n < account {
            return false;
        }
        // 校验取款账户余额是否充足
        if self.balance[account - 1] < money {
            return false;
        }
        self.balance[account - 1] -= money;
        true
    }
}
