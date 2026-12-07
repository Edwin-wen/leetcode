// ============================================================================
// 2704. 相等还是不相等 - 方法一：闭包断言对象
//
// 【题目描述】
// 请你编写一个名为 expect 的函数，用于帮助开发人员测试他们的代码。它应该接受任何值 val 并返回一个包含以下两个函数的对象。
//
// - toBe(val) 接受另一个值并在两个值相等（ === ）时返回 true 。如果它们不相等，则应抛出错误 "Not Equal" 。
//
// - notToBe(val) 接受另一个值并在两个值不相等（ !== ）时返回 true 。如果它们相等，则应抛出错误 "Equal" 。
//
// 示例 1：
//
// 输入：func = () => expect(5).toBe(5)
// 输出：{"value": true}
// 解释：5 === 5 因此该表达式返回 true。
//
// 示例 2：
//
// 输入：func = () => expect(5).toBe(null)
// 输出：{"error": "Not Equal"}
// 解释：5 !== null 因此抛出错误 "Not Equal".
//
// 示例 3：
//
// 输入：func = () => expect(5).notToBe(null)
// 输出：{"value": true}
// 解释：5 !== null 因此该表达式返回 true.
//
// 【算法思路】
// expect(val) 通过闭包捕获待测值 val，返回一个包含 toBe 与 notToBe 两个断言方法的对象。
// toBe(expected) 使用严格相等 === 校验，不相等则抛出 「Not Equal」 错误，否则返回 true；notToBe(expected) 在严格相等时抛出 「Equal」 错误，否则返回 true。
//
// 【图示推演】
// 1. expect(5).toBe(5)       -> 5 === 5，返回 true
// 2. expect(5).toBe(null)    -> 5 !== null，抛出 Error(「Not Equal」)
// 3. expect(5).notToBe(null) -> 5 !== null，返回 true
// 4. expect(5).notToBe(5)    -> 5 === 5，抛出 Error(「Equal」)
//
// 【复杂度分析】
// - 时间复杂度：O(1)，单次严格相等比较。
// - 空间复杂度：O(1)，闭包仅保存单个引用 val。
// ============================================================================

type ToBeOrNotToBe = {
    toBe: (val: any) => boolean;
    notToBe: (val: any) => boolean;
};

function expect(val: any): ToBeOrNotToBe {
    // 返回挂载两个断言方法的对象，闭包捕获初始值 val
    return {
        toBe: (toBeVal: any) => {
            // 若 val 与目标值不严格相等，抛出 Not Equal 异常
            if (val !== toBeVal) {
                throw new Error('Not Equal');
            }
            return true;
        },
        notToBe: (notToBeVal: any) => {
            // 若 val 与目标值严格相等，抛出 Equal 异常
            if (val === notToBeVal) {
                throw new Error('Equal');
            }
            return true;
        },
    };
}

/**
 * expect(5).toBe(5); // true
 * expect(5).notToBe(5); // throws "Equal"
 */
