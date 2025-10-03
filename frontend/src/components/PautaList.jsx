import React, { useEffect, useState } from 'react'
import api from '../api'

export default function PautaList() {
  const [pautas, setPautas] = useState([])

  const load = async () => {
    const res = await api.get('/pautas')
    setPautas(res.data)
  }

  useEffect(()=>{ load() }, [])

  const abrirSessao = async (id) => {
    await api.post(`/pautas/${id}/sessao`)
    load()
  }

  const verResultado = async (id) => {
    const res = await api.get(`/pautas/${id}/resultado`)
    alert(`Resultado - SIM: ${res.data.sim} | NAO: ${res.data.nao}`)
  }

  return (
    <div className="mt-4">
      <h3 className="font-semibold">Pautas</h3>
      <ul className="mt-2 space-y-2">
        {pautas.map(p => (
          <li key={p.id} className="flex justify-between items-center border p-2 rounded">
            <div>
              <div className="font-medium">{p.titulo}</div>
              <div className="text-sm text-gray-600">{p.descricao}</div>
            </div>
            <div className="flex gap-2">
              <button className="bg-green-500 text-white px-3 py-1 rounded" onClick={()=>abrirSessao(p.id)}>Abrir Sessão</button>
              <button className="bg-gray-700 text-white px-3 py-1 rounded" onClick={()=>verResultado(p.id)}>Resultado</button>
            </div>
          </li>
        ))}
      </ul>
    </div>
  )
}
