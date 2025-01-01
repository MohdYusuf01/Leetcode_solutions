/**
 * @param {integer} xyz
 * @return { increment: Function, decrement: Function, reset: Function }
 */
var createCounter = function(xyz) {
    let present = xyz;
    return{
        increment: ()=> ++present,
        decrement: ()=> --present,
        reset: ()=> present = xyz,
    }
    
};

/**
 * const counter = createCounter(5)
 * counter.increment(); // 6
 * counter.reset(); // 5
 * counter.decrement(); // 4
 */
