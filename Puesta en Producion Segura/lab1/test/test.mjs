import { assert } from 'chai';
import { greet } from '../src/greeting.js';
import { farewell } from '../src/farewell.js';

describe('Testing greeting and farewell modules', function() {
    it('should greet the person with their name', function() {
        const result = greet('Alice');
        assert.equal(result, 'Hello, Alice!');
    });

    it('should say goodbye to the person with their name', function() {
        const result = farewell('Bob');
        assert.equal(result, 'Goodbye, Bob!');
    });
});
