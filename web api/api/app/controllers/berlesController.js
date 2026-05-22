import Berles from '../models/berles.js'

const BerlesController = {
    async index(req, res) {
        try {
            await BerlesController.tryIndex(req, res)
        }catch(error) {
            res.status(500)
            res.json({
                success: false,
                message: 'Error! The query is failed!',
                error: error.message
            })
        }
    },

    async tryIndex(req, res) {
        const berlesek = await Berles.findAll()
        res.status(200)
        res.json({
            success: true,
            data: berlesek
        })
    },
    async show(req, res) {
        try {
            await BerlesController.tryShow(req, res)
        }catch(error) {
            res.status(500)
            res.json({
                success: false,
                message: 'Error! The query is failed!',
                error: error.message
            })
        }
    },
    async tryShow(req, res) {
        const berles = await Berles.findByPk(req.params.id)
        res.status(200)
        res.json({
            success: true,
            data: berles
        })
    },
    async store(req, res) {
        try {
            await BerlesController.tryStore(req, res)
        }catch(error) {
            res.status(500)
            res.json({
                success: false,
                message: 'Error! The query is failed!',
                error: error.message
            })
        }
    },
    async tryStore(req, res) {
        const berles = await Berles.create(req.body)
        res.status(201)
        res.json({
            success: true,
            data: berles
        })
    },
    async update(req, res) {
        try {
            await BerlesController.tryUpdate(req, res)
        }catch(error) {
            let actualMessage = '';
            if(error.message == 'Fail! Record not found!') {
                actualMessage = error.message
                res.status(404)
            }else {
                res.status(500)
                actualMessage = 'Fail! The query is failed!'
            }
            
            res.json({
                success: false,
                message: actualMessage
            })
        }
    },
    async tryUpdate(req, res) {
        const recordNumber = await Berles.update(req.body, {
            where: { id: req.params.id }
        })
        if(recordNumber == 0) {
            throw new Error('Fail! Record not found!')
        }
        const berles = await Berles.findByPk(req.params.id)
        res.status(200)
        res.json({
            success: true,
            data: berles
        })
    },
    async destroy(req, res) {
        try {
            await BerlesController.tryDestroy(req, res)
        }catch(error) {
            res.status(500)
            res.json({
                success: false,
                message: 'Error! The query is failed!',
                error: error.message
            })
        }
    },
    async tryDestroy(req, res) {
        const berles = await Berles.destroy({
            where: { id: req.params.id }
        })
        res.status(200)
        res.json({
            success: true,
            data: berles
        })
    }
}

export default BerlesController
