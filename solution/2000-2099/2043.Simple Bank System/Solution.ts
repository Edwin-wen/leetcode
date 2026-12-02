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

class Bank {
    balance: number[];
    constructor(balance: number[]) {
        this.balance = balance;
    }

    transfer(account1: number, account2: number, money: number): boolean {
        if (
            account1 > this.balance.length ||
            account2 > this.balance.length ||
            // 校验转账账户编号合法且转出账户余额足够
            money > this.balance[account1 - 1]
        )
            return false;
        this.balance[account1 - 1] -= money;
        this.balance[account2 - 1] += money;
        return true;
    }

    deposit(account: number, money: number): boolean {
        // 校验存款账户编号合法性
        if (account > this.balance.length) return false;
        this.balance[account - 1] += money;
        return true;
    }

    withdraw(account: number, money: number): boolean {
        // 校验取款账户编号合法且余额足够
        if (account > this.balance.length || money > this.balance[account - 1]) {
            return false;
        }
        this.balance[account - 1] -= money;
        return true;
    }
}

/**
 * Your Bank object will be instantiated and called as such:
 * var obj = new Bank(balance)
 * var param_1 = obj.transfer(account1,account2,money)
 * var param_2 = obj.deposit(account,money)
 * var param_3 = obj.withdraw(account,money)
 */
