import test from 'node:test';
import assert from 'node:assert/strict';

import { formatDate, getDefaultPassDate } from './date.js';

test('formatDate preserves the local calendar day for ISO dates', () => {
  assert.equal(formatDate('2026-03-23', 'dd MMM'), '23 Mar');
});

test('getDefaultPassDate returns the local Monday without UTC drift', () => {
  const RealDate = Date;

  class FakeDate extends RealDate {
    constructor(...args) {
      if (args.length === 0) {
        super('2026-03-23T00:30:00+01:00');
        return;
      }
      super(...args);
    }

    static now() {
      return new RealDate('2026-03-23T00:30:00+01:00').getTime();
    }
  }

  global.Date = FakeDate;
  try {
    assert.equal(getDefaultPassDate(), '2026-03-23');
  } finally {
    global.Date = RealDate;
  }
});
