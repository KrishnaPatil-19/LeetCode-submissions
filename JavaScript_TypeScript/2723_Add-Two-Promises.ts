type P = Promise<number>

async function addTwoPromises(promise1: P, promise2: P): P {
    const results = await Promise.all([promise1, promise2]);

    const [a, b] = results;

    return a + b;
};

/**
 * addTwoPromises(Promise.resolve(2), Promise.resolve(2))
 *   .then(console.log); // 4
 */