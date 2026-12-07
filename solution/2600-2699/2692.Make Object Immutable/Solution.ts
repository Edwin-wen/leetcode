// ============================================================================
// 2692. 使对象不可变 - 方法一：递归 Proxy 代理
//
// 【算法思路】
// 利用 JavaScript 的 Proxy 拦截对对象属性赋值、数组下标赋值以及数组原地修改方法的调用，按题目要求抛出对应格式的字符串错误。
// 通过 DFS 自底向上递归处理所有非空对象/数组属性：若是数组，先为 pop/push/shift/unshift/splice/sort/reverse 7 个方法套上 apply 拦截代理，再对数组本身套上 arrayHandler；若是普通对象则套上 objectHandler。
//
// 【图示推演】
// 1. obj = {x: 5} -> 套上 objectHandler，执行 obj.x = 5 时触发 set 陷阱，抛出 「Error Modifying: x」
// 2. arr = [1, 2, 3] -> 套上 arrayHandler 与方法代理：
//    arr[1] = {} -> 触发 arrayHandler.set，抛出 「Error Modifying Index: 1」
//    arr.push(4) -> 触发 fnHandler.apply，抛出 「Error Calling Method: push」
//
// 【复杂度分析】
// - 时间复杂度：O(N)，N 为 JSON 对象树中的所有节点总数，每个嵌套对象/数组访问一次。
// - 空间复杂度：O(N)，用于递归栈及为每个嵌套对象/数组创建 Proxy。
// ============================================================================

type Obj = Array<any> | Record<any, any>;

function makeImmutable(obj: Obj): Obj {
    const arrayHandler: ProxyHandler<Array<any>> = {
        // 数组代理：拦截任意下标赋值并抛出指定格式字符串
        set: (_, prop) => {
            throw `Error Modifying Index: ${String(prop)}`;
        },
    };
    const objectHandler: ProxyHandler<Record<any, any>> = {
        // 对象代理：拦截任意键赋值并抛出指定格式字符串
        set: (_, prop) => {
            throw `Error Modifying: ${String(prop)}`;
        },
    };
    const fnHandler: ProxyHandler<Function> = {
        // 方法代理：拦截数组变更方法调用并抛出方法名错误
        apply: target => {
            throw `Error Calling Method: ${target.name}`;
        },
    };
    const fn = ['pop', 'push', 'shift', 'unshift', 'splice', 'sort', 'reverse'];
    const dfs = (obj: Obj) => {
        for (const key in obj) {
            // 递归将所有深层嵌套的非空对象或数组转换为不可变代理
            if (typeof obj[key] === 'object' && obj[key] !== null) {
                obj[key] = dfs(obj[key]);
            }
        }
        if (Array.isArray(obj)) {
            // 对数组的 7 个原地修改方法套上 apply 拦截器后再代理数组本身
            fn.forEach(f => (obj[f] = new Proxy(obj[f], fnHandler)));
            return new Proxy(obj, arrayHandler);
        }
        return new Proxy(obj, objectHandler);
    };
    return dfs(obj);
}

/**
 * const obj = makeImmutable({x: 5});
 * obj.x = 6; // throws "Error Modifying x"
 */
