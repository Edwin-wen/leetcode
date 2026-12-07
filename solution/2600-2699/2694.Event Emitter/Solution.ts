// ============================================================================
// 2694. 事件发射器 - 方法一：Map + Set 维护订阅列表
//
// 【算法思路】
// 使用 Map<string, Set<Callback>> 将每个事件名映射到对应的回调函数集合；JavaScript 的 Set 既按插入顺序迭代，又支持 O(1) 删除指定回调。
// subscribe 时将回调加入对应事件的 Set 并返回包含 unsubscribe 闭包的句柄；emit 时若事件存在则按订阅顺序依次调用各回调并收集返回值，否则返回空数组。
//
// 【图示推演】
// 1. sub = emitter.subscribe('onClick', cb1) -> d['onClick'] = Set{cb1}
// 2. emitter.emit('onClick') -> 遍历 Set 调用 cb1()，返回 [99]
// 3. sub.unsubscribe() -> 从 d['onClick'] 中 O(1) 删除 cb1，返回 undefined
// 4. emitter.emit('onClick') -> Set 为空，返回 []
//
// 【复杂度分析】
// - 时间复杂度：subscribe 与 unsubscribe 均为 O(1)；emit 为 O(k)，k 为该事件当前的订阅回调数。
// - 空间复杂度：O(M)，M 为所有事件当前活跃的订阅总数。
// ============================================================================

type Callback = (...args: any[]) => any;
type Subscription = {
    unsubscribe: () => void;
};

class EventEmitter {
    private d: Map<string, Set<Callback>> = new Map();

    subscribe(eventName: string, callback: Callback): Subscription {
        // 将回调函数按订阅顺序加入该事件对应的 Set 集合
        this.d.set(eventName, (this.d.get(eventName) || new Set()).add(callback));
        return {
            unsubscribe: () => {
                // 通过闭包在退订时从对应事件的 Set 中 O(1) 移除该回调
                this.d.get(eventName)?.delete(callback);
            },
        };
    }

    emit(eventName: string, args: any[] = []): any {
        const callbacks = this.d.get(eventName);
        if (!callbacks) {
            return [];
        }
        // 按订阅顺序依次执行所有回调并收集返回值数组
        return [...callbacks].map(callback => callback(...args));
    }
}

/**
 * const emitter = new EventEmitter();
 *
 * // Subscribe to the onClick event with onClickCallback
 * function onClickCallback() { return 99 }
 * const sub = emitter.subscribe('onClick', onClickCallback);
 *
 * emitter.emit('onClick'); // [99]
 * sub.unsubscribe(); // undefined
 * emitter.emit('onClick'); // []
 */
