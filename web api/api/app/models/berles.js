import { DataTypes } from 'sequelize'
import sequelize from '../database/database.js'

const Berles = sequelize.define('berlesek', {

    id: {
        type: DataTypes.INTEGER,
        primaryKey: true,
        autoIncrement: true
    },

    uid: {
        type: DataTypes.INTEGER,
        allowNull: false
    },

    chefId: {
        type: DataTypes.INTEGER,
        allowNull: false
    },

    startDate: {
        type: DataTypes.DATE,
        allowNull: false
    },

    endDate: {
        type: DataTypes.DATE,
        allowNull: false
    },

    dailyRate: {
        type: DataTypes.INTEGER,
        allowNull: false
    },

    baseFee: {
        type: DataTypes.INTEGER,
        allowNull: false
    },

    
    totalPrice: {
        type: DataTypes.VIRTUAL,
        get() {
            const start = new Date(this.startDate)
            const end = new Date(this.endDate)

            const days =
                (end - start) / (1000 * 60 * 60 * 24)

            return this.baseFee + (days * this.dailyRate)
        }
    }

}, {
    timestamps: false,
    freezeTableName: true
})

export default Berles