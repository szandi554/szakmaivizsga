import db from '../../app/models/modrels.js';

async function up({ context: QueryInterface }) {

  const data = [

    {
      uid: 1,
      chefId: 2,
      startDate: new Date('2026-06-10'),
      endDate: new Date('2026-06-15'),
      dailyRate: 100,
      baseFee: 200
    },

    {
      uid: 2,
      chefId: 3,
      startDate: new Date('2026-07-01'),
      endDate: new Date('2026-07-05'),
      dailyRate: 120,
      baseFee: 150
    }

  ];

  if (db.Berles) {

    await db.Berles.bulkCreate(data);

  } else {

    await QueryInterface.bulkInsert('berlesek', data);

  }
}

async function down({ context: QueryInterface }) {
  await QueryInterface.bulkDelete('berlesek');
}

export { up, down }